package com.designPatterns.creational;

interface Notification {
	void notified();
}

class SMSNotification implements Notification {

	@Override
	public void notified() {
		System.out.println("Notification sent via SMS");
	}
}

class EmailNotification implements Notification {

	@Override
	public void notified() {
		System.out.println("Notification sent via Email");
	}
}

class ViberNotification implements Notification {

	@Override
	public void notified() {
		System.out.println("Notification sent via viber");
	}
}

class NotifyFactory {

	Notification sendNotification(String type) throws Exception {
		if (type.equalsIgnoreCase("SMS"))
			return new SMSNotification();
		else if (type.equalsIgnoreCase("Email"))
			return new EmailNotification();
		else if (type.equalsIgnoreCase("Viber"))
			return new ViberNotification();
		else
			throw new Exception("Illegal notification type");
	}

}

public class FactoryDesign {

	public static void main(String[] args) {
		NotifyFactory notifyFactory = new NotifyFactory();
		try {
			Notification sendNotification = notifyFactory.sendNotification("Viber");
			sendNotification.notified();
			Notification sendNotification2 = notifyFactory.sendNotification("email");
			sendNotification2.notified();

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
