#  ____            _     _
# |  _ \ ___  __ _(_)___| |_ _ __ _   _
# | |_) / _ \/ _` | / __| __| '__| | | |
# |  _ <  __/ (_| | \__ \ |_| |  | |_| |
# |_| \_\___|\__, |_|___/\__|_|   \__, |
#            |___/                |___/

data "aws_ecr_authorization_token" "token" {
  provider    = aws.registry
  registry_id = "932649585884"
}



#  _   _      _             ____      _
# | | | | ___| |_ __ ___   |  _ \ ___| | ___  __ _ ___  ___
# | |_| |/ _ \ | '_ ` _ \  | |_) / _ \ |/ _ \/ _` / __|/ _ \
# |  _  |  __/ | | | | | | |  _ <  __/ |  __/ (_| \__ \  __/
# |_| |_|\___|_|_| |_| |_| |_| \_\___|_|\___|\__,_|___/\___|
module "deploy_via_helm" {
  source           = "git@scm.ul.mediametrie.fr:terraform-commons/mm.k8s-helm-deploy.git?ref=1.0.1"
  release_name     = local.release_name
  namespace        = local.namespace
  chart_name       = local.chart_name
  chart_version    = local.chart_version
  chart_repository = local.registry_common_uri
  values = [
    templatefile(format("%s/%s", path.module, local.template_values), {
      env                        = local.env
      aws_account_id             = local.account_id
      project_name               = local.project_name
      install_name               = local.install_name
      consul_host                = var.consul_host
      consul_port                = var.consul_port
      consul_path                = var.consul_path
      pod_cpu_request            = local.pod_cpu_request
      pod_memory_request         = local.pod_memory_request
      pod_cpu_limit              = local.pod_cpu_limit
      pod_memory_limit           = local.pod_memory_limit
      ingress_group_name         = local.ingress_name
      image_tag                  = local.image_tag
      image_repository           = local.image_repository
      iam_role_arn               = aws_iam_role.panel_iam_pivot_panel_role.arn
      account_id                 = local.account_id
      sqs_queue_url              = aws_sqs_queue.pivot_panel_sqs.url
      region                     = local.region
      img_python                 = local.image_python
    })
  ]
}
