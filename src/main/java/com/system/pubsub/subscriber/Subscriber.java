package com.system.pubsub.subscriber;

import com.system.pubsub.entites.Message;

public interface Subscriber {

	public String getId();

	public void message(Message message);

}
