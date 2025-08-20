data "aws_kms_key" "pivot-panel-secrets-kms" {
  key_id = "alias/pivot-panel-secrets-kms"
}
data "aws_iam_policy_document" "pivot_panel_policy_document_for_secrets" {
  //KMS
  statement {
    sid = "KMS"
    actions =  [
      "kms:Decrypt",
      "kms:Encrypt",
      "kms:GenerateDataKey*",
      "kms:DescribeKey",
      "kms:ReEncrypt*",
    ]
    resources = [data.aws_kms_key.pivot-panel-secrets-kms.arn]
  }
}

data "aws_iam_policy_document" "pivot_panel_policy_document" {

  statement {
    sid = "SQS"
    actions =  [
      "sqs:GetQueueAttributes",
      "sqs:ReceiveMessage"
    ]
    resources = [
      aws_sqs_queue.pivot_panel_sqs.arn
    ]

  }

  //DLQ
  statement {
    sid = "DLQ"
    actions =  [
      "sqs:SendMessage"
    ]
    resources = [
      aws_sqs_queue.pivot_panel_dlq.arn
    ]
  }

  //KMS
  statement {
    sid = "KMS"
    actions =  [
      "kms:Decrypt",
      "kms:GenerateDataKey"
    ]
    resources = [aws_kms_key.sqs_kms_pivot_panel.arn]
  }
}

resource "aws_iam_role" "panel_iam_pivot_panel_role" {
  name = local.iam_role_name

  # Terraform's "jsonencode" function converts a
  # Terraform expression result to valid JSON syntax.
  assume_role_policy = jsonencode({
    Version = "2012-10-17"
    Statement = [
      {
        Action = "sts:AssumeRole"
        Effect = "Allow"
        Sid    = "1"
        Principal = {
          "AWS": format("arn:aws:iam::%s:role/mm-eks-keda-mm-eks-%s-%s", local.account_id,var.env,local.region)
        }
      },
      {
        Sid       = "2"
        Effect    = "Allow"
        Principal = {
          "Federated": format("arn:aws:iam::%s:oidc-provider/oidc.eks.%s.amazonaws.com/id/%s", local.account_id,local.region,local.oidc_provider)//"arn:aws:iam::059643189982:oidc-provider/oidc.eks.eu-west-3.amazonaws.com/id/EDCDEAA7665F32214CAFAED7BC647C69"
        }
        Action    = "sts:AssumeRoleWithWebIdentity"
        Condition = {
          StringEquals={
            "oidc.eks.eu-west-3.amazonaws.com/id/EDCDEAA7665F32214CAFAED7BC647C69:sub": "system:serviceaccount:pivot-panel:pivot-panel-live",
            "oidc.eks.eu-west-3.amazonaws.com/id/EDCDEAA7665F32214CAFAED7BC647C69:aud": "sts.amazonaws.com"
          }
        }
      }
    ]
  })

  tags = merge(
    {
      Name  = local.iam_role_name
    }
    , local.common_tags)
}


resource "aws_iam_role_policy" "panel_iam_pivot_panel_policy" {
  name = "panel-pivot_panel-access-sqs-and-kms-policy"
  role = aws_iam_role.panel_iam_pivot_panel_role.id

  # Terraform's "jsonencode" function converts a
  # Terraform expression result to valid JSON syntax.
  policy = data.aws_iam_policy_document.pivot_panel_policy_document.json
}

resource "aws_iam_role_policy" "panel_iam_secret_pivot_panel_policy" {
  name = "panel-pivot_panel-access-secrets-kms-policy"
  role = aws_iam_role.panel_iam_pivot_panel_role.id

  # Terraform's "jsonencode" function converts a
  # Terraform expression result to valid JSON syntax.
  policy = data.aws_iam_policy_document.pivot_panel_policy_document_for_secrets.json
}



# Création du rôle IAM assumé par EventBridge Pipe
resource "aws_iam_role" "eventbridge_pivot_panel_pipe_role" {
  name = local.eventbridge_role_name

  assume_role_policy = jsonencode({
    Version = "2012-10-17",
    Statement = [{
      Effect = "Allow",
      Principal = {
        Service = "pipes.amazonaws.com"
      },
      Action = "sts:AssumeRole"
    }]
  })
}

resource "aws_iam_role_policy" "eventbridge_pivot_panel_pipe_policy" {
  name   = "panel-pivot_panel_access_sqs_policy"
  role   = aws_iam_role.eventbridge_pivot_panel_pipe_role.id
  policy = data.aws_iam_policy_document.eventbridge_pipe_pivot_panel_policy_doc.json
}

# Politique IAM permettant l'accès à la file SQS et au topic SNS
data "aws_iam_policy_document" "eventbridge_pipe_pivot_panel_policy_doc" {


  statement {
    sid      = "AllowEventBridgeToReadFromSQS"
    effect   = "Allow"
    actions   = [
      "sqs:ReceiveMessage",
      "sqs:DeleteMessage",
      "sqs:GetQueueAttributes",
      "sqs:ChangeMessageVisibility"
    ]
    resources = [aws_sqs_queue.pivot_panel_dlq.arn]

  }

  statement {
    sid      = "AllowEventBridgeToDecryptData"
    effect   = "Allow"
    actions   = [
      "kms:Decrypt",
      "kms:GenerateDataKey"
    ]
    resources = [aws_kms_key.sqs_kms_pivot_panel.arn]

  }

  statement {
    sid      = "AllowEventBridgeToPublishToSNS"
    effect   = "Allow"
    actions  = [
      "sns:Publish"
    ]
    resources = [local.sns_monitoring_nagios_arn]
  }
}


