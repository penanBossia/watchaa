resource "aws_cloudwatch_log_group" "pivot-panel-pipe-cloudwatch" {
  name = "pivot-panel-pipe-target"
}
resource "aws_pipes_pipe" "dlq_to_sns__pivot_panel_pipe" {
  name        = "dlq-to-sns-pivot-panel-pipe"
  description = "Transfère les messages de la DLQ FIFO vers le topic SNS de monitoring Nagios"

  role_arn = aws_iam_role.eventbridge_pivot_panel_pipe_role.arn
  source   = aws_sqs_queue.pivot_panel_dlq.arn
  target   = local.sns_monitoring_nagios_arn

  log_configuration {
    include_execution_data = ["ALL"]
    level                  = "ERROR"
    cloudwatch_logs_log_destination {
      log_group_arn = aws_cloudwatch_log_group.pivot-panel-pipe-cloudwatch.arn
    }
    }

  source_parameters {

    sqs_queue_parameters {
      batch_size                         = 1
    }
  }

  target_parameters {
    input_template = <<EOF
{
  "AlarmDescription": "DEV_Pivot_Panel|Pivot_panel_ws|Message non traité",
  "NewStateValue": "OK",
  "NewStateReason": "Message DLQ reçu: <$.Messages[0].Body>",
  "StateChangeTime": "<aws.pipes.event.ingestion-time>"
}
EOF
  }
}
