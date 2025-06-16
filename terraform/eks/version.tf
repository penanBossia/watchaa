terraform {
  required_version = ">= 1.7.0"
  required_providers {
    aws = {
      source  = "hashicorp/aws"
      version = "~> 5.94.1"
    }
    consul = {
      source  = "hashicorp/consul"
      version = "~> 2.20.0"
    }
  }
}
