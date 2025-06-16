variable "consul_host" {
  type = string
}

variable "consul_port" {
  type = string
}

variable "consul_path" {
  type = string
}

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

variable "aws_accounts_mapping" {}



