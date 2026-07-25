package manager.ui;

import java.util.LinkedList;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.Clipboard;
import javafx.scene.input.ClipboardContent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import manager.code.Erzeuger;

public class App extends Application {

	private String anmeldePasswortPath = "passwort.txt";
	private String generiertePasswortPath = "generiert.txt";

	Button loginbtn = new Button("Login");
	Label anmeldePasswortLabel = new Label("Passwort: ");
	//TextField anmeldePasswortFeld = new TextField();
	PasswordField anmeldePasswortFeld = new PasswordField(); 

	Label loginLabel = new Label();
	Button aendernKnopf = new Button("Ändern");
	Label anmeldePasswortAendern = new Label("Passwort ändern: ");
	TextField anmeldePasswortAendernFeld = new TextField ();

	TextField grund = new TextField();
	TextField anmeldeName = new TextField();
	TextField generiertesPasswort = new TextField();
	Button generierenButton = new Button("Generieren");
	Button generiertSpeichern = new Button("Speichern");

	Label laenge = new Label("Passwort länge: ");
	TextField laengeText = new TextField("20");
	RadioButton mitSonderzeichen = new RadioButton("Mit Sonderzeichen");
	RadioButton ohneSonderzeichen = new RadioButton("Ohne Sonderzeichen");
	private final ToggleGroup rbGrp = new ToggleGroup();

	Label loeschenNrLabel = new Label("Nr: ");
	TextField loeschenNrText = new TextField();
	Button loeschBtn = new Button("löschen");
	private int i = 0; //Wie hat der sich den hier rein geschlichen? Wer weiß, ist bestimmt wichtig haha

	Insets in = new Insets(10);
	LinkedList<Erzeuger> gradHinzugefügt = new LinkedList<Erzeuger>();
	Erzeuger er = new Erzeuger();
	private PasswordTable tabelle = new PasswordTable(gradHinzugefügt);

	public void start(Stage primaryStage) {
		tabelle.getSelectionModel().setCellSelectionEnabled(true);
		grund.setPromptText("Wofür");
		grund.setPrefWidth(200);
		anmeldeName.setPromptText("Anmeldename");
		anmeldeName.setPrefWidth(200);
		generiertesPasswort.setPromptText("Passwort");
		generiertesPasswort.setPrefWidth(200);
		anmeldePasswortFeld.setPromptText("Passwort");
		anmeldePasswortAendernFeld.setPromptText("neues anmelde Passwort");
		loeschenNrText.setPromptText("löschen");
		laengeText.setPromptText("Länge");
		mitSonderzeichen.setSelected(true);
		mitSonderzeichen.setToggleGroup(rbGrp);
		ohneSonderzeichen.setToggleGroup(rbGrp);
		loginLabel.setTextFill(Color.color(1, 0, 0));
		primaryStage.setTitle("Anmelden");

		//Anmeldeseite
		VBox anmeldung = new VBox(5);
		anmeldung.getChildren().addAll(anmeldePasswortLabel, anmeldePasswortFeld, loginbtn, loginLabel);
		BorderPane borderLogin = new BorderPane();
		borderLogin.setCenter(anmeldung);
		borderLogin.setPadding(in);

		//Angemeldet
		//Oben
		HBox angemeldet = new HBox(5);
		anmeldePasswortAendernFeld.setPrefWidth(370);
		angemeldet.getChildren().addAll(anmeldePasswortAendern,anmeldePasswortAendernFeld,aendernKnopf);
		angemeldet.setAlignment(Pos.CENTER);
		BorderPane borderAngemeldet = new BorderPane();
		borderAngemeldet.setTop(angemeldet);
		//BorderPane.setMargin(angemeldet, new Insets(10));

		//Mitte
		HBox laengeBox = new HBox(5);
		laengeText.setPrefWidth(30);
		laengeBox.getChildren().addAll(laenge,laengeText,mitSonderzeichen, ohneSonderzeichen);
		laengeBox.setAlignment(Pos.CENTER);
		
		HBox generierFelder = new HBox(5);
		generierFelder.getChildren().addAll(grund,anmeldeName,generiertesPasswort);
		generierFelder.setAlignment(Pos.CENTER);
		
		HBox zweiKnöpfe = new HBox(5);
		zweiKnöpfe.getChildren().addAll(generierenButton,generiertSpeichern);
		
		HBox loeschen = new HBox(5);
		loeschen.getChildren().addAll(loeschenNrLabel, loeschenNrText, loeschBtn);
		loeschen.setAlignment(Pos.CENTER);
		
		VBox mitte = new VBox(5);
		mitte.getChildren().addAll(laengeBox,generierFelder,zweiKnöpfe,tabelle, loeschen);
		borderAngemeldet.setCenter(mitte);
		BorderPane.setMargin(mitte, new Insets(20));

		Scene anmeldeScene = new Scene(borderLogin, 300,250);
		Scene richtigeScene = new Scene(borderAngemeldet,600,600);
		primaryStage.setScene(anmeldeScene);
		primaryStage.show();

		loginbtn.setOnAction(e-> {
			//			System.out.println("Anmeldeknopf gedrückt");
			if (er.anmeldePasswortpruefen(anmeldePasswortFeld.getText(), anmeldePasswortPath)) {
				System.out.println("Passwort richtig!");
				primaryStage.setScene(richtigeScene);	
				primaryStage.setTitle("Passwortmanager");
				gradHinzugefügt = er.anmeldePasswortLaden(generiertePasswortPath, anmeldePasswortPath, generiertePasswortPath);
				tabelle.refreshSongs(gradHinzugefügt);
			} else {
				System.out.println("Passwort falsch!");
				i++;
				if(i >= 0 && i<=2) loginLabel.setText("Falsches Passwort!");
				else if (i> 2 && i<= 4) loginLabel.setText("Haha, kannst du bitte chillen");
				else {
					Platform.exit();
					System.exit(0);
				}
			}
		});

		aendernKnopf.setOnAction(e-> {
			er.anmeldePasswortSpeichern(anmeldePasswortPath, anmeldePasswortAendernFeld.getText(), null);
		});

		generierenButton.setOnAction(e -> {
			try {
				er.setPasswortLaenge(Integer.parseInt(laengeText.getText()));
				generiertesPasswort.setText(er.erstelleSicheresPasswort(mitSonderzeichen.isSelected()));
			} catch (Exception b) {

			}
		});

		generiertSpeichern.setOnAction(e -> {
			gradHinzugefügt.add(new Erzeuger(grund.getText(),anmeldeName.getText(),generiertesPasswort.getText()));
			tabelle.refreshSongs(gradHinzugefügt);
			er.anmeldePasswortSpeichern(generiertePasswortPath, "", gradHinzugefügt);
		});
		loeschBtn.setOnAction(e -> {
			if(!loeschenNrText.getText().equals("")) {
				try {
					int index = Integer.parseInt(loeschenNrText.getText());
					if(index >= 1 && index <= gradHinzugefügt.size()) {
						gradHinzugefügt.remove(--index);
						tabelle.refreshSongs(gradHinzugefügt);
						er.anmeldePasswortSpeichern(generiertePasswortPath, "", gradHinzugefügt);
						return;
					}
				} catch (Exception e1) {
					//Fehler nicht behandelt weil juckt?
				}
			}
			loeschenNrText.setText("nicht valide Nummer");
		});
		tabelle.setOnKeyPressed(event -> {
		    if (event.isControlDown() && event.getCode().toString().equals("C")) { // Strg + C
		        Erzeuger selectedItem = tabelle.getSelectionModel().getSelectedItem();
		        if (selectedItem != null) {
		            int columnIndex = tabelle.getSelectionModel().getSelectedCells().get(0).getColumn();
		            TableColumn<Erzeuger, ?> column = tabelle.getColumns().get(columnIndex);

		            // Extrahiere den Zelleninhalt
		            Object cellValue = column.getCellData(selectedItem);
		            if (cellValue != null) {
		                // Kopiere den Inhalt in die Zwischenablage
		                final Clipboard clipboard = Clipboard.getSystemClipboard();
		                final ClipboardContent content = new ClipboardContent();
		                content.putString(cellValue.toString());
		                clipboard.setContent(content);
		            }
		        }
		    }
		});
	}
	public static void main(String[] args) {
	    launch(args);
	}
}