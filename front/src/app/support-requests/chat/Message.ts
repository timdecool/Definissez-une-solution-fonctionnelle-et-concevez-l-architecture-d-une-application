export interface Message {
  id: string;
  requestId: string;
  content: string;
  author: string;
  authorType: string
  createdAt: Date;
}
