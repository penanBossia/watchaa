provider "consul" {
  address    = local.consul_address
  scheme     = local.consul_scheme
  datacenter = local.consul_datacenter
}

provider "aws" {
  assume_role {
    role_arn = format("arn:aws:iam::%s:role/Cross_Admin_Role", local.account_id)
  }
  region = local.region
}