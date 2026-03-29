package com.system.pubsub.entites;

import java.time.LocalDateTime;

public class Message {

	private String message;
	private LocalDateTime timestamp;

	public Message(String message) {
		this.message = message;
		this.timestamp = LocalDateTime.now();
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}

	@Override
	public String toString() {
		return "Message [ Thread Name : " + Thread.currentThread().getName() + " message=" + message + ", timestamp="
				+ timestamp + "]";
	}

}
