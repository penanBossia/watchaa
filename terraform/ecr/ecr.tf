module "ecr" {
  source = "git::git@scm.ul.mediametrie.fr:terraform-commons/mm.aws.ecr.git?ref=APH-1652"
  env    = var.env


  repository_name  = local.project_name
  repository_prefix = "apatch"    # Optionnel, par défaut "apatch"

  consul_host = var.consul_host
  consul_port = var.consul_port
  consul_path = var.consul_path


  # Configuration AWS
  deploy_region    = local.deploy_region
  deploy_role_arn  = local.deploy_role_arn

  # Configuration du repository
  force_delete     = local.force_delete        # Optionnel, par défaut false
  max_image_count  = local.max_image_count          # Optionnel, par défaut 30
  delay_retention = 7

  # Rôles IAM additionnels pour l'accès en lecture
  additional_reader_roles = [
    format("arn:aws:iam::%s:role/mm-eks-%s-%s-cluster-20241014142455148200000001",local.account_id,var.env,local.deploy_region)
  ]

  # Tags obligatoires
  tags = {
    project_name              = local.project_name
    BillingBusinessApp        = local.BillingBusinessApp
    BillingBusinessAppRole    = local.BillingBusinessAppRole
    BillingBusinessCustom     = local.BillingBusinessCustom
    ProduitIT                 = local.project_name
    Owner                     = local.Owner
    OwnerContact              = local.OwnerContact
    version_lot               = local.version_lot
    project_terraform_version = local.project_terraform_version
    project_ansible_version   = local.project_ansible_version
    project_conf_version      = local.project_conf_version
    DISPONIBILITE             = local.DISPONIBILITE
    TRACABILITE               = local.TRACABILITE
    INTEGRITE                 = local.INTEGRITE
    CONFIDENTIALITE           = local.CONFIDENTIALITE
  }
}
