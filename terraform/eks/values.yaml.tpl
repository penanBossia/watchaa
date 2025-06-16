# Default values for mm-common-chart.
# This is a YAML-formatted file.
# Declare variables to be passed into your templates.

# As this chart serves as a template and is used by multiple Mediametrie teams, it is imperative to override the resource names with this variable: fullnameOverride
fullnameOverride: "${project_name}-${install_name}" # A utiliser quand on déploie un produit IT
nameOverride: "" # A utiliser dans le cadre de déploiement de composants

deployment: true
statefulset: false

replicaCount: 1
isFargateApp: false

image:
  repository: '${image_repository}'
  pullPolicy: Always
  tag: '${image_tag}'

env:
  system:
    ANSIBLE_CONSUL_HOST: '${consul_host}'
    ANSIBLE_CONSUL_PORT: '${consul_port}'
    ANSIBLE_CONSUL_PATH: '${consul_path}'
    MM_ENV: '${env}'
    MM_PROJECT_NAME: '${project_name}'
    MM_INSTALL_NAME: '${install_name}'

  secrets:
    ADMIN_NAME:
      secret: pivot-panel-secrets
      key: pivot_panel_admin_username
    ADMIN_PWD:
      secret: pivot-panel-secrets
      key: pivot_panel_admin_password

# Specifies whether to synchronize AWS Secret Manager secrets
secretmanager:
  enabled: true
  secrets:
    - name: pivot-panel-secrets
      targetname: pivot-panel-secrets
      refreshInterval: 12h


serviceAccount:
  create: true
  annotations:
    eks.amazonaws.com/role-arn: arn:aws:iam::${account_id}:role/${iam_role_name}
  name: ""

# Use the NodePort type if need to use the service from outside the cluster (like exposing service with alb ingress)
service:
  type: NodePort
  port: 8080

ingress:
  enabled: false
scaledJobs:
  pivot-sender:
    image: "059643189982.dkr.ecr.eu-west-3.amazonaws.com/apatch/pivot-panel:${img_python}"
    pollingInterval: 60         #optionnal
    minReplicaCount: 0
    maxReplicaCount: 1          #optionnal
    activeDeadlineSeconds: 300  #optionnal
    backoffLimit: 3             #optionnal
    triggers:
      - type: "aws-sqs-queue"
        metadata:
          # example for sqs trigger
          queueURL: "${sqs_queue_url}"
          awsRegion: "${region}"
          queueLength: "0"

resources:
  requests:
    cpu: ${pod_cpu_request}
    memory: ${pod_memory_request}
  limits:
    cpu: ${pod_cpu_limit}
    memory: ${pod_memory_limit}

autoscaling: {}

probe:
  path: /pivot-panel/actuator/health
  parameters:
    initialDelaySeconds: 60
    # livenessprobe: {}
    # readinessprobe: {}

podAnnotations: {}
