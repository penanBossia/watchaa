variable "consul_host" {}

variable "consul_port" {}

variable "consul_path" {}

variable "env" {
  type = string
}

variable "consul_datacenter" {
  description = "Consul Datacenter by Environment"
  type        = map(string)
  default = {
    dev    = "dev"
    shared = "mgmt"
    prep   = "mgmt"
    prod   = "prod"
  }
}

variable "aws_accounts_mapping" {
  type = map(list(string))
  description = "Mapping of environment to AWS account IDs"
  default = {
    dev  = ["059643189982"]
    pfi  = ["259095735471"]
    prep = ["117614650720"]
    prod = ["587839229003"]
  }
}