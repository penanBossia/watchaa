resource "aws_kms_key" "sqs_kms_pivot_panel" {
  description             = "Clé KMS pour chiffrer les messages SQS"
  enable_key_rotation     = true  # Rotation automatique des clés chaque an
  deletion_window_in_days = 30    # Délai avant suppression si nécessaire
}
resource "aws_kms_alias" "sqs_kms_pivot_panel_alias" {
  name          = "alias/kms-for-sqs-pivot-panel"
  target_key_id = aws_kms_key.sqs_kms_pivot_panel.key_id
}

resource "aws_kms_key_policy" "sqs_kms_pivot_panel_policy" {
  key_id = aws_kms_key.sqs_kms_pivot_panel.id
  policy = data.aws_iam_policy_document.sqs_kms_pivot_panel_policy_document.json
}

data "aws_iam_policy_document" "sqs_kms_pivot_panel_policy_document" {


  statement {
    sid = "Account root Permissions"
    actions = [
      "kms:*"
    ]
    principals {
      type        = "AWS"
      identifiers = [
        format("arn:aws:iam::%s:root", local.account_id)
      ]
    }

    resources = [aws_kms_key.sqs_kms_pivot_panel.arn]
  }
  statement {
      sid    = "AllowSQSUseOfKMSKey"
      effect = "Allow"
      principals {
        type        = "AWS"
        identifiers = [
          aws_iam_role.panel_iam_pivot_panel_role.arn,
          aws_iam_role.eventbridge_pivot_panel_pipe_role.arn
        ]
      }
        condition {
        test = "ForAnyValue:StringEquals"
        variable = "aws:PrincipalArn"
        values =  [
                aws_sqs_queue.pivot_panel_dlq.arn,
                aws_sqs_queue.pivot_panel_sqs.arn,
                format("arn:aws:pipes:%s:%s:pipe/dlq-to-sns-pivot-panel-pipe",local.region,local.account_id)
          ]
        }

      actions   = [
        "kms:Encrypt",
        "kms:Decrypt",
        "kms:ReEncrypt*",
        "kms:GenerateDataKey*",
        "kms:DescribeKey"
      ]
      resources = [aws_kms_key.sqs_kms_pivot_panel.arn]
    }
  statement {
    sid = "AllowSecurityHubAccess"
    actions = [
      "kms:GetKeyPolicy",
      "kms:DescribeKey"
    ]
    principals {
      type        = "Service"
      identifiers = [
        "securityhub.amazonaws.com"
      ]
    }
    resources = [aws_kms_key.sqs_kms_pivot_panel.arn]
  }

    statement {
      sid    = "AllowCrossAdminRole"
      effect = "Allow"
      principals {
        type        = "AWS"
        identifiers = [
        format("arn:aws:iam::%s:role/Cross_Admin_Role", local.account_id)
        ]
      }
      actions   = [
        "kms:Decrypt",
        "kms:ReEncrypt*",
        "kms:GenerateDataKey*",
        "kms:DescribeKey"
      ]
      resources = [aws_kms_key.sqs_kms_pivot_panel.arn]
    }
}


