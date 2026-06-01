package com.raj.websocket;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionConnectedEvent;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

@Component
public class TrackingSocketPublisher {

	@EventListener
	public void handleConnect(SessionConnectedEvent event) {
		System.out.println("Client Connected");
	}
	
	@EventListener
	public void handleDisconnect(SessionDisconnectEvent event) {
		System.out.println("Client Disconneted");
	}
}
