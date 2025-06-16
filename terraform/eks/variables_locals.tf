locals {

  account_id = lookup(var.aws_accounts_mapping,var.env,[])[0]
  sns_monitoring_nagios_arn = format("arn:aws:sns:%s:%s:monitoring-nagios", local.region,local.account_id)

  //Variables consul
  consul_address    = format("%s:%s", var.consul_host, var.consul_port)
  consul_scheme     = tonumber(var.consul_port) == 443 ? "https" : "http"
  consul_datacenter = var.consul_datacenter[var.env]

  //Variables liés à zone eu-west-1 ou eu-west-3
  region                = data.consul_key_prefix.all.subkeys["terraform/region"]
  deploy_role_arn       = format("arn:aws:iam::%s:role/Cross_Admin_Role", local.account_id)

  //Variables pour la gestion du cluster
  cluster_role_arn     = format("arn:aws:iam::%s:role/Cross_Admin_Role", local.account_id)
  cluster_region       = data.consul_key_prefix.all.subkeys["terraform/region"]
  cluster_name         = format("mm-eks-%s-%s", var.env,local.cluster_region)

  //Variables pour la configuration d'EKS
  release_name          = format("%s-%s", local.project_name, local.install_name)
  ingress_name          = local.release_name

  namespace             = data.consul_key_prefix.all.subkeys["terraform/namespace"]
  common_chart_name     = "mm-common-chart"
  common_chart_version  = "0.2.1"
  registry_common_uri   = format("oci://%s", split("/", data.aws_ecr_repository.registry.repository_url)[0])
  template_values       = "values.yaml.tpl"
  deploy_registry_arn   = "arn:aws:iam::932649585884:role/Cross_Admin_Role"

  #IAM
  iam_role_name              = "pivot-panel-role"
  eventbridge_role_name      = "eventbridge-pivot-panel-pipe-role"


  //Variables pour la configuration du POD
  pod_cpu_request       = data.consul_key_prefix.all.subkeys["terraform/pod_cpu_request"]
  pod_cpu_limit         = data.consul_key_prefix.all.subkeys["terraform/pod_cpu_limit"]
  pod_memory_request    = data.consul_key_prefix.all.subkeys["terraform/pod_memory_request"]
  pod_memory_limit      = data.consul_key_prefix.all.subkeys["terraform/pod_memory_limit"]

  //Variables provenant du fichier de configuration de consul pour terraform
  produit_commercial            = data.consul_key_prefix.all.subkeys["terraform/produit_commercial"]
  project_name                  = data.consul_key_prefix.all.subkeys["terraform/project_name"]
  billing_business_app          = data.consul_key_prefix.all.subkeys["terraform/billing_business_app"]
  billing_business_app_role     = data.consul_key_prefix.all.subkeys["terraform/billing_business_app_role"]
  billing_business_custom       = data.consul_key_prefix.all.subkeys["terraform/billing_business_custom"]
  produit-it                    = data.consul_key_prefix.all.subkeys["terraform/produit-it"]
  composant-it                  = data.consul_key_prefix.all.subkeys["terraform/composant-it"]
  owner                         = data.consul_key_prefix.all.subkeys["terraform/owner"]
  owner_contact                 = data.consul_key_prefix.all.subkeys["terraform/owner_contact"]

  //Variables provenant du template XLR
  project_terraform_version     = data.consul_key_prefix.all.subkeys["xlrelease/project_terraform_version"]
  project_ansible_version       = data.consul_key_prefix.all.subkeys["xlrelease/project_ansible_version"]
  project_conf_version          = data.consul_key_prefix.all.subkeys["xlrelease/project_configuration_version"]
  #ecr_repo                      = data.consul_key_prefix.all.subkeys["terraform/ecr_repo"]
  //image_tag                     = data.consul_key_prefix.all.subkeys["xlrelease/version_lot"]
  image_tag                     = "1.0.3-feature-APH-1441-1504180029-SNAPSHOT"
  image_repository              = format("%s.dkr.ecr.eu-west-3.amazonaws.com/%s", local.account_id, data.consul_key_prefix.all.subkeys["terraform/ecr_repo"] )
  install_name                  = data.consul_key_prefix.all.subkeys["xlrelease/install_name"]
  version_lot                   = data.consul_key_prefix.all.subkeys["xlrelease/version_lot"]
  image_python                  = "0.0.1-feature-APH-1540-1704101557-SNAPSHOT"


  //Variables nécéssaires
  env                           = data.consul_key_prefix.all.subkeys["mm-env"]


  common_tags = {
    produit_commercial            = local.produit_commercial
    produit_it                    = local.project_name
    batch_name                    = local.project_name
    app_stack                     = local.install_name
    BillingBusinessApp            = local.billing_business_app
    BillingBusinessAppRole        = local.billing_business_app_role
    BillingBusinessCustom         = local.billing_business_custom
    Produit-IT                    = local.produit-it
    Composant-IT                  = local.composant-it
    Owner                         = local.owner
    OwnerContact                  = local.owner_contact
    batch_version                 = local.version_lot
    Version_Project_Terraform     = local.project_terraform_version
    Version_Project_Ansible       = local.project_ansible_version
    conf_batch_version            = local.project_conf_version
    env                           = local.env
    resource-name                 = local.project_name

  }

}
