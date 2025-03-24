# Les valeurs de user, url et password sont vides, il faut les saisir manuellement depuis la console AWS, après déploiement.

resource "aws_secretsmanager_secret" "pivot_panel_secretmanager" {
  name = "pivot-panel-secrets"
  kms_key_id = aws_kms_key.pivot_panel_kms.arn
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
        format("arn:aws:iam::%s:role/mm-eks-%s-%s-cluster-20241014142455148200000001", local.account_id,var.env,local.region)
      ]
    }
    resources = [aws_secretsmanager_secret.pivot_panel_secretmanager.arn]



  }
}
