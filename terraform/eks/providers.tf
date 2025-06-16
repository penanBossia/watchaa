provider "consul" {
  address    = local.consul_address
  scheme     = local.consul_scheme
  datacenter = local.consul_datacenter
}

provider "aws" {
  assume_role {
    role_arn = local.deploy_role_arn
  }
  region = local.region
  default_tags {
    tags = local.common_tags
  }
}

provider "aws" {
  alias = "registry"
  assume_role {
    role_arn = local.deploy_registry_arn
  }
  region = "eu-west-1"
}

# Kubernetes cluster can be anywhere
provider "aws" {
  alias = "k8s"
  assume_role {
    role_arn = local.cluster_role_arn
  }
  region = local.cluster_region
}

data "aws_eks_cluster" "main" {
  provider = aws.k8s
  name     = local.cluster_name
}

provider "helm" {
  kubernetes {
    host                   = data.aws_eks_cluster.main.endpoint
    cluster_ca_certificate = base64decode(data.aws_eks_cluster.main.certificate_authority[0].data)
    exec {
      api_version = "client.authentication.k8s.io/v1beta1"
      command     = "aws"
      args        = ["eks", "--region", local.cluster_region, "get-token", "--cluster-name", local.cluster_name, "--role-arn", local.cluster_role_arn, "--output", "json"]
    }
  }
  # localhost registry with password protection
  registry {
    url      = data.aws_ecr_authorization_token.token.proxy_endpoint
    username = data.aws_ecr_authorization_token.token.user_name
    password = data.aws_ecr_authorization_token.token.password
  }
  experiments {
    manifest = true
  }


}

provider "kubernetes" {
  host                   = data.aws_eks_cluster.main.endpoint
  cluster_ca_certificate = base64decode(data.aws_eks_cluster.main.certificate_authority[0].data)
  exec {
    api_version = "client.authentication.k8s.io/v1beta1"
    command     = "aws"
    args        = ["eks", "--region", local.cluster_region, "get-token", "--cluster-name", local.cluster_name, "--role-arn", local.cluster_role_arn, "--output", "json"]
  }
}
