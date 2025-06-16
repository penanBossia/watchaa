provider "aws" {
  assume_role {
    role_arn = local.deploy_role_arn
  }
  region = local.deploy_region
}

provider "consul" {
  address    = local.consul_address
  scheme     = local.consul_scheme
  datacenter = local.consul_datacenter
}