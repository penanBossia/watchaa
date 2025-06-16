resource "random_password" "password_pivot_panel_admin" {
  length           = 16
  special          = true
  override_special = "+=-!,:[]{}"
}

resource "random_password" "password_pivot_panel_user" {
  length           = 16
  special          = true
  override_special = "+=-!,:[]{}"
}

locals {
  password_pivot_panel_admin = random_password.password_pivot_panel_admin.result
}

locals {
  password_pivot_panel_user = random_password.password_pivot_panel_user.result
}


# Création  des secrets de connexion à la base de données oracle du Pole Panel
resource "aws_secretsmanager_secret_version" "pivot_panel" {
  secret_id     = aws_secretsmanager_secret.pivot_panel_secretmanager.id
  secret_string = jsonencode(
    {
      pivot_panel_user_username   = "PIVOT_PANEL_USER"
      pivot_panel_user_password   = local.password_pivot_panel_user
      pivot_panel_admin_username  = "PIVOT_PANEL_ADMIN"
      pivot_panel_admin_password  = local.password_pivot_panel_admin
    }
  )
  depends_on = [ aws_secretsmanager_secret.pivot_panel_secretmanager ]
}

resource "aws_secretsmanager_secret_policy" "panel_secretmanager_pivot_panel" {
  secret_arn = aws_secretsmanager_secret.pivot_panel_secretmanager.arn
  policy     = data.aws_iam_policy_document.pivot_panel_policy_document.json
}