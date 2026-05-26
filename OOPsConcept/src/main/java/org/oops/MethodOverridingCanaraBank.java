package org.oops;

public class MethodOverridingCanaraBank extends MethodOverridingStateBank {

	private void deposit() {
		System.out.println("deposit 10%");
	}

	@Override
	public void savings() {
		// TODO Auto-generated method stub
		System.out.println("Savings 20%");
	}

	public static void main(String[] args) {

		MethodOverridingCanaraBank moc = new MethodOverridingCanaraBank();
		moc.deposit();
		moc.loan();
		moc.savings();
	}

}
