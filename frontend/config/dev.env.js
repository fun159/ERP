'use strict'

module.exports = {
  NODE_ENV: '"development"',
  BASE_API: JSON.stringify(process.env.ERP_DEV_BASE_API || 'http://127.0.0.1:8893'),
  WS_API: JSON.stringify(process.env.ERP_DEV_WS_API || 'ws://127.0.0.1:8893'),
  WF_BASE_API: JSON.stringify(process.env.ERP_WF_BASE_URL || 'http://127.0.0.1:8089'),
  ERP_SIGN_SECRET: JSON.stringify(process.env.ERP_SIGN_SECRET || 'erp-team-local-sign')
}
