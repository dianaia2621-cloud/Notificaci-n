package ejerciciosherencia;


public class EmailNotificacion extends Notificacion {
	private String direccionEmail;

	public EmailNotificacion(String mensaje, String direccionEmail) {
		super(mensaje);
		this.direccionEmail = direccionEmail;
	}
		@Override
	    public void enviar() {
	        System.out.println("Enviando email a " + direccionEmail + ": " + getMensaje());
	    }

	

	@Override
	public String toString() {
		return "EmailNotificacion [direccionEmail=" + direccionEmail + "]";
	}

}