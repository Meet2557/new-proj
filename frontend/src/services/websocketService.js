import { Client } from "@stomp/stompjs";
import SockJS from "sockjs-client";

export const createWsClient = () => new Client({
  webSocketFactory: () => new SockJS(import.meta.env.VITE_WS_URL || "http://localhost:8080/ws"),
  reconnectDelay: 5000
});
