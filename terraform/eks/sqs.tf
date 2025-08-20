resource "aws_sqs_queue" "pivot_panel_sqs" {
  name                        = local.sqs_name
  fifo_queue                  = local.sqs_fifo_queue
  content_based_deduplication = local.sqs_content_based_deduplication
  message_retention_seconds   = local.sqs_message_retention_seconds  # 14 jours (max autorisé)
  kms_master_key_id           = aws_kms_key.sqs_kms_pivot_panel.arn  # Chiffrement SSE-KMS par défaut
  kms_data_key_reuse_period_seconds = 300
}


resource "aws_sqs_queue" "pivot_panel_dlq" {
  name                              = local.dlq_name
  fifo_queue                        = local.dlq_fifo_queue
  content_based_deduplication       = local.dlq_content_based_deduplication
  message_retention_seconds         = local.dlq_message_retention_seconds  # 15 jours
  kms_master_key_id                 = aws_kms_key.sqs_kms_pivot_panel.arn  # Chiffrement SSE-KMS pour la DLQ
  kms_data_key_reuse_period_seconds = 300
}