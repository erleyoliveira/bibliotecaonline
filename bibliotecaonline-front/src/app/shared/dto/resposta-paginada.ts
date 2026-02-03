export interface RespostaPaginada<T> {
  content: T[];
  totalElements: number;
  totalPages: number;
  size: number;
  number: number;
}