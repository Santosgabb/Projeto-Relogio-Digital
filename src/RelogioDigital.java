import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

public class RelogioDigital extends Application {

	final DateTimeFormatter HORAS = DateTimeFormatter.ofPattern("HH:mm:ss");
	
	
	@Override
	public void start(Stage palco) throws Exception {
		//DEFININDO LABEL
		
		Label rotTempo = new Label();
		rotTempo.setStyle("-fx-font-size: 24pt; -fx-text-fill: blue; ");
		
		//criando KeyFrame eutilizando uma expressao lambda com uma ação
		KeyFrame keyAtualiza = new KeyFrame(Duration.ZERO, e-> {
			rotTempo.setText(LocalDateTime.now().format(HORAS));
		});
		
		//Atualização em seg..
		KeyFrame keyIntervalo = new KeyFrame(Duration.seconds(1));
		
		//add os keyFrame
		Timeline relogio = new Timeline();
		relogio.getKeyFrames().addAll(keyAtualiza,keyIntervalo);
		
		
		//ação de atualizar a cada segungo
		//vai rodar a cada segundo
	
		relogio.setCycleCount(Animation.INDEFINITE);
		relogio.play();// inicia a Timeline
	
		//criando o layout
		VBox vboxLayout = new VBox(rotTempo);
		vboxLayout.setAlignment(Pos.CENTER);//posiciona
		vboxLayout.setStyle("-fx-background-color: red;");//cor que queremos
		
		//encaminha tudo pra ser exibido
		Scene cena = new Scene(vboxLayout,210,150);
		
		palco.setTitle("Relogio Digital");
		palco.setScene(cena);
		palco.show();
	
	}
	
	
	//metdo main
	public static void main(String[] args) {
		launch(args);
	}
	

}
