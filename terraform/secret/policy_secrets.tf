# Les valeurs de user, url et password sont vides, il faut les saisir manuellement depuis la console AWS, après déploiement.

resource "aws_secretsmanager_secret" "pivot_panel_secretmanager" {
  name = "pivot-panel-secret"
  kms_key_id = aws_kms_key.pivot_panel_kms.arn
  recovery_window_in_days = 0
  tags = local.common_tags
}

data "aws_iam_policy_document" "pivot_panel_policy_document" {

  statement {
    sid = "EnableAccesSecret"
    actions = [
      "secretsmanager:GetSecretValue",
      "secretsmanager:DescribeSecret",
      "secretsmanager:ListSecretVersionIds"
    ]
    effect = "Allow"
    principals {
      type        = "AWS"
      identifiers = [
        format("arn:aws:iam::%s:role/pivot-panel-role", local.account_id),
        format("arn:aws:iam::%s:role/external_secrets_mm-eks-%s-%s", local.account_id,local.env,local.region)
      ]
    }
    resources = [aws_secretsmanager_secret.pivot_panel_secretmanager.arn]
  }
  statement {
    sid = "AccountRootPermissions"
    actions = [
      "secretsmanager:*"
    ]
    principals {
      type        = "AWS"
      identifiers = [
        format("arn:aws:iam::%s:root", local.account_id)
      ]
    }

    resources = [aws_secretsmanager_secret.pivot_panel_secretmanager.arn]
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
      "secretsmanager:GetSecretValue",
      "secretsmanager:DescribeSecret",
      "secretsmanager:ListSecretVersionIds",
      "secretsmanager:DeleteSecret"
    ]
    resources = [aws_secretsmanager_secret.pivot_panel_secretmanager.arn]
  }
}
