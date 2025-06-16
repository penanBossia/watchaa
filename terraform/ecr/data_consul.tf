data "consul_key_prefix" "all" {
  path_prefix = trimprefix(format("%s/", trimsuffix(var.consul_path, "/")), "/")
}
