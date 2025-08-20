resource "aws_kms_key" "pivot_panel_kms" {
  description             = "Key for Panel Secret Manager"
  deletion_window_in_days = 10
  enable_key_rotation     = true

  tags                    = merge(
    {
      Name = "panel-secretmanager-kms"
    }
    , local.common_tags)

}
resource "aws_kms_alias" "pivot_panel_kms_alias" {
  name          = "alias/pivot-panel-secrets-kms"
  target_key_id = aws_kms_key.pivot_panel_kms.key_id
}

resource "aws_kms_key_policy" "pivot_panel_kms_key_policy" {
  key_id = aws_kms_key.pivot_panel_kms.key_id
  policy = data.aws_iam_policy_document.pivot_panel_kms_kms_iam_policy_document.json
}

data "aws_iam_policy_document" "pivot_panel_kms_kms_iam_policy_document" {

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

    resources = [ aws_kms_key.pivot_panel_kms.arn ]
  }

  statement {
    sid = "AllowAccessForKeyAdministrators"
    actions = [
      "kms:Create*",
      "kms:Describe*",
      "kms:Enable*",
      "kms:List*",
      "kms:Put*",
      "kms:Update*",
      "kms:Revoke*",
      "kms:Disable*",
      "kms:Get*",
      "kms:Delete*",
      "kms:TagResource",
      "kms:UntagResource",
      "kms:ScheduleKeyDeletion",
      "kms:CancelKeyDeletion",
      "kms:Encrypt",
      "kms:Decrypt",
      "kms:ReEncrypt*",
      "kms:DescribeKey",
      "kms:GenerateDataKey*"
    ]
    principals {
      type        = "AWS"
      identifiers = [
        format("arn:aws:iam::%s:role/Cross_Admin_Role", local.account_id)
      ]
    }

    resources = [ aws_kms_key.pivot_panel_kms.arn ]
  }

  statement {
    sid = "AllowAccessToEKSCluster"
    actions = [
      "kms:Encrypt",
      "kms:Decrypt",
      "kms:ReEncrypt*",
      "kms:DescribeKey",
      "kms:GenerateDataKey*"
    ]
    principals {
      type        = "AWS"
      identifiers = [
        format("arn:aws:iam::%s:role/pivot-panel-role", local.account_id),
        format("arn:aws:iam::%s:role/external_secrets_mm-eks-%s-%s", local.account_id,local.env,local.region)
      ]
    }

    resources = [ aws_kms_key.pivot_panel_kms.arn ]
  }


//Statement permettant au security hub de checker les bonnes practices de la clef KMS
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
    resources = [ aws_kms_key.pivot_panel_kms.arn ]
  }

  statement {
    sid       = "Disallow Blacklisted action patterns from external aws accounts"
    effect    = "Deny"
    actions   = [
      "kms:*"
    ]
    resources = [ aws_kms_key.pivot_panel_kms.arn ]
    principals {
      type        = "AWS"
      identifiers = ["*"]
    }


    condition {
      test     = "StringNotEquals"
      variable = "aws:PrincipalAccount"
      values   = lookup(var.aws_accounts_mapping,var.env,[])
    }
  }
  depends_on = [ aws_kms_key.pivot_panel_kms ]
}