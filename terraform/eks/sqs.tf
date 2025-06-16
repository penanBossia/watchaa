resource "aws_sqs_queue" "pivot_panel_sqs" {
  name                        = "pivot-panel.fifo"
  fifo_queue                  = true
  content_based_deduplication = true
  message_retention_seconds   = 1209600  # 14 jours (max autorisé)
  kms_master_key_id           = aws_kms_key.sqs_kms_pivot_panel.arn  # Chiffrement SSE-KMS par défaut
}


resource "aws_sqs_queue" "pivot_panel_dlq" {
  name                              = "dlq-pivot-panel"
  fifo_queue                        = false
  content_based_deduplication       = false
  message_retention_seconds         = 1209600  # 15 jours
  kms_master_key_id                 = aws_kms_key.sqs_kms_pivot_panel.arn  # Chiffrement SSE-KMS pour la DLQ
  kms_data_key_reuse_period_seconds = 300
}