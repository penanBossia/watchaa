data "aws_ecr_repository" "registry" {
  provider = aws.registry
  name     = local.common_chart_name
}