package com.POC;

import java.util.Scanner;

public class MatrimonyPOC {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		String name = "Pavan";
		String regName = null;
		String regPassword = null;
		boolean isRegistered = false;

		System.out.println("Welcome to the registration page!");
		System.out.println("Name: " + name);
		System.out.println("Enter your age: ");
		int age = sc.nextInt();
		System.out.println("Specify your gender (M/F): ");
		char gender = sc.next().charAt(0);
		System.out.println("Set a strong password: ");
		String password = sc.next();

		if (gender != 'M' && gender != 'F') {
			System.out.println("Invalid gender! Enter M or F.");
		} else if ((gender == 'M' && age >= 21) || (gender == 'F' && age >= 18)) {
			System.out.println("Registration successful! 😎");
			regName = name;
			regPassword = password;
			isRegistered = true;
		} else {
			System.out.println("Sorry, not eligible for registration🤐");
		}

		if (!isRegistered) {
			System.out.println("Please register first!");
		} else {
			System.out.println("\n----- Login -----");
			System.out.println("Enter your name: ");
			String loginName = sc.next();
			System.out.println("Enter your password: ");
			String loginPassword = sc.next();

			if (!loginName.equals(regName)) {
				System.out.println("User not found. Please register first.");
			} else if (!loginPassword.equals(regPassword)) {
				System.out.println("Incorrect Password!");
			} else {
				System.out.println("Welcome back, " + regName + "! 🎉");

				sc.nextLine();
				System.out.println("\n----- Build Profile -----");
				System.out.println("What is your education: ");
				String edu = sc.nextLine();
				System.out.println("What is your job: ");
				String job = sc.nextLine();
				System.out.println("What is your salary: ");
				double salary = sc.nextDouble();

				if (salary <= 0) {
					System.out.println("Enter valid amount!");
				} else {
					sc.nextLine();
					System.out.println("Where are you from: ");
					String location = sc.nextLine();
					System.out.println("What are your hobbies: ");
					String hobbies = sc.nextLine();

					System.out.println("\n========== YOUR PROFILE ==========");
					System.out.println("Name       : " + regName);
					System.out.println("Age        : " + age);
					System.out.println("Gender     : " + gender);
					System.out.println("Education  : " + edu);
					System.out.println("Profession : " + job);
					System.out.println("Income     : " + salary);
					System.out.println("City       : " + location);
					System.out.println("Hobbies    : " + hobbies);
					System.out.println("==================================");

					System.out.println("\n----- Search Matches -----");
					System.out.println("Looking for (M/F): ");
					char prefGender = sc.next().charAt(0);
					System.out.println("Preferred city: ");
					sc.nextLine();
					String prefCity = sc.nextLine();
					System.out.println("Minimum expected age: ");
					int prefAge = sc.nextInt();

					String matchName = "sri";
					int matchAge = 22;
					char matchGender = 'F';
					String matchCity = "Hyd";

					if (prefGender != matchGender) {
						System.out.println("Gender preference not matching");
					} else {
						if (!prefCity.equalsIgnoreCase(matchCity)) {
							System.out.println("City preference not matching");
						} else {
							if (prefAge > matchAge) {
								System.out.println("Age preference not matching");
							} else {
								System.out.println("\n💝 MATCH FOUND! 💝");
								System.out.println("Name: " + matchName + " | Age: " + matchAge + " | Gender: "
										+ matchGender + " | City: " + matchCity);
							}
						}
					}
				}
			}
		}

		sc.close();
	}
}
