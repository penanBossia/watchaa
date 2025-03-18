locals {

  account_id = lookup(var.aws_accounts_mapping,var.env,[])[0]

  //Variables consul
  consul_address    = format("%s:%s", var.consul_host, var.consul_port)
  consul_scheme     = tonumber(var.consul_port) == 443 ? "https" : "http"
  consul_datacenter = var.consul_datacenter[var.env]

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
  region                        = data.consul_key_prefix.all.subkeys["terraform/region"]

  //Variables provenant du template XLR
  project_terraform_version     = data.consul_key_prefix.all.subkeys["xlrelease/project_terraform_version"]
  project_ansible_version       = data.consul_key_prefix.all.subkeys["xlrelease/project_ansible_version"]
  project_conf_version = data.consul_key_prefix.all.subkeys["xlrelease/project_configuration_version"]


  //Variables nécéssaires
  env                           = data.consul_key_prefix.all.subkeys["mm-env"]
  install_name                  = data.consul_key_prefix.all.subkeys["mm-install-name"]
  version_lot                   = data.consul_key_prefix.all.subkeys["mm-lot-version"]


  common_tags = {
    produit_commercial        = local.produit_commercial
    produit_it                = local.project_name
    batch_name                = local.project_name
    app_stack                 = local.install_name
    BillingBusinessApp        = local.billing_business_app
    BillingBusinessAppRole    = local.billing_business_app_role
    BillingBusinessCustom     = local.billing_business_custom
    Produit-IT                = local.produit-it
    Composant-IT              = local.composant-it
    Owner                     = local.owner
    OwnerContact              = local.owner_contact
    batch_version             = local.version_lot
    Version_Project_Terraform = local.project_terraform_version
    Version_Project_Ansible   = local.project_ansible_version
    conf_batch_version        = local.project_conf_version
    env                       = local.env
    resource-name             = local.project_name

  }

}
