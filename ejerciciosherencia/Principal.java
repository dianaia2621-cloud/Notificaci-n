package ejerciciosherencia;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EmailNotificacion noti = new EmailNotificacion("Tu pedido ha sido enviado", "naia2621@gmail.com");
        noti.enviar();
        System.out.println(noti);
    }
}

	

