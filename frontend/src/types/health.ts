/** Shape of GET /api/health response */
export interface AppHealth {
  status: 'UP' | 'DOWN';
  application: string;
}

/** Shape of GET /api/health/database response when UP */
export interface DatabaseHealthUp {
  timestamp: string;
  status: 'UP';
  database: string;
  selectResult: number;
}

/** Shape of GET /api/health/database response when DOWN */
export interface DatabaseHealthDown {
  timestamp: string;
  status: 'DOWN';
  rootCause?: string;
  sqlState?: string;
  errorType?: string;
  suggestion?: string;
}

export type DatabaseHealth = DatabaseHealthUp | DatabaseHealthDown;
