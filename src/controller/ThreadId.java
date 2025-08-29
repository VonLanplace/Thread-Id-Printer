package controller;

public class ThreadId extends Thread {
	String texto;

	public ThreadId(String texto) {
		this.texto = texto;
	}

	@Override
	public void run() {
		go();
	}

	private void go() {
		System.out.print(texto);
		System.out.print(threadId());
		super.run();
	}
}
