locals {
  #Locals pour déploiement
  deploy_region                    = data.consul_key_prefix.all.subkeys["terraform/aws_region"]
  deploy_role_arn                  = data.consul_key_prefix.all.subkeys["terraform/deploy_role_arn"]
  account_id                       = lookup(var.aws_accounts_mapping, var.env, [])[0]

  #Locals pour configuration repository ECR
  force_delete                     = data.consul_key_prefix.all.subkeys["terraform/force_delete"]
  max_image_count                  = data.consul_key_prefix.all.subkeys["terraform/max_image_count"]

  #Locals pour les tags
  project_name                     = data.consul_key_prefix.all.subkeys["xlrelease/project"]
  BillingBusinessApp               = data.consul_key_prefix.all.subkeys["terraform/billing_business_app"]
  BillingBusinessAppRole           = data.consul_key_prefix.all.subkeys["terraform/billing_business_app_role"]
  BillingBusinessCustom            = data.consul_key_prefix.all.subkeys["terraform/billing_business_custom"]
  Owner                            = data.consul_key_prefix.all.subkeys["terraform/Owner"]
  OwnerContact                     = data.consul_key_prefix.all.subkeys["terraform/OwnerContact"]
  version_lot                      = data.consul_key_prefix.all.subkeys["xlrelease/version_lot"]
  project_terraform_version        = data.consul_key_prefix.all.subkeys["xlrelease/project_terraform_version"]
  project_ansible_version          = data.consul_key_prefix.all.subkeys["xlrelease/project_ansible_version"]
  project_conf_version             = data.consul_key_prefix.all.subkeys["xlrelease/project_conf_version"]
  DISPONIBILITE                    = data.consul_key_prefix.all.subkeys["terraform/DISPONIBILITE"]
  TRACABILITE                      = data.consul_key_prefix.all.subkeys["terraform/TRACABILITE"]
  INTEGRITE                        = data.consul_key_prefix.all.subkeys["terraform/INTEGRITE"]
  CONFIDENTIALITE                  = data.consul_key_prefix.all.subkeys["terraform/CONFIDENTIALITE"]

  //Variables consul
  consul_address    = format("%s:%s", var.consul_host, var.consul_port)
  consul_scheme     = tonumber(var.consul_port) == 443 ? "https" : "http"
  consul_datacenter = var.consul_datacenter[var.env]
}