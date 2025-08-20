data "aws_ecr_repository" "registry" {
  provider = aws.registry
  name     = local.chart_name
}