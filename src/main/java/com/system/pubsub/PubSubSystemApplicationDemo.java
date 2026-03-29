package com.system.pubsub;

import java.util.Scanner;

import com.system.pubsub.subscriber.AlertSubscriber;
import com.system.pubsub.subscriber.NewsSubscriber;
import com.system.pubsub.subscriber.Subscriber;

public class PubSubSystemApplicationDemo {

	public static void main(String[] args) {
		PubSubSystemApplication pubSubService = PubSubSystemApplication.getInstance();

		// --- Create Subscribers ---
		Subscriber sportsFan1 = new NewsSubscriber("SportsFan1");
		Subscriber sportsFan2 = new NewsSubscriber("SportsFan2");
		Subscriber techie1 = new NewsSubscriber("Techie1");
		Subscriber allNewsReader = new NewsSubscriber("AllNewsReader");
		Subscriber systemAdmin = new AlertSubscriber("SystemAdmin");

		// --- Create Topics and Subscriptions ---
		final String SPORTS_TOPIC = "SPORTS";
		final String TECH_TOPIC = "TECH";
		final String WEATHER_TOPIC = "WEATHER";

		pubSubService.createTopic(SPORTS_TOPIC);
		pubSubService.createTopic(TECH_TOPIC);
		pubSubService.createTopic(WEATHER_TOPIC);

		pubSubService.subscribe(SPORTS_TOPIC, sportsFan1);
		pubSubService.subscribe(SPORTS_TOPIC, sportsFan2);
		pubSubService.subscribe(SPORTS_TOPIC, allNewsReader);
		pubSubService.subscribe(SPORTS_TOPIC, systemAdmin);

//		pubSubService.subscribe(TECH_TOPIC, techie1);
//		pubSubService.subscribe(TECH_TOPIC, allNewsReader);
		Scanner sc = new Scanner(System.in);
		while (true) {
			System.out.println("Please enter the value : ");

			int loop = sc.nextInt();
			for (int i = 0; i < loop; i++) {
				pubSubService.publish(SPORTS_TOPIC, "Team A wins the championship! " + i);
			}

			System.out.println("You want to continue (YES/NO) : ");
			int value = sc.nextInt();
			if (value == 0) {
				System.exit(0);
			}
		}
	}

}
