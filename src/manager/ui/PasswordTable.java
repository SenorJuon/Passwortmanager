package manager.ui;

import java.util.LinkedList;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.EventHandler;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import manager.code.Erzeuger;

public class PasswordTable extends TableView<Erzeuger> {
	private ObservableList<Erzeuger> tableData;

	/**
	 * Initialises the table with the data from the PlayList and sets table headers
	 * @param playList
	 */
	public PasswordTable(LinkedList<Erzeuger> daten) {
		//this.playList = playList;
		this.tableData = FXCollections.observableArrayList(daten);
		//for(Erzeuger er : daten) tableData.add(er);
		setItems(tableData);

//		TableColumn<Integer, String> nrColumn = new TableColumn<>("Nr.");
//		nrColumn.setCellValueFactory(		
//				new PropertyValueFactory<Integer, String>("album"));
//		nrColumn.setSortable(false);

		TableColumn<Erzeuger, String> grundColumn = new TableColumn<>("Grund");
		grundColumn.setCellValueFactory(
				new PropertyValueFactory<Erzeuger, String>("wofür"));
		grundColumn.setSortable(false);
		
		TableColumn<Erzeuger, String> anmeldeNameColumn = new TableColumn<>("Anmeldename");
		anmeldeNameColumn.setCellValueFactory(
				new PropertyValueFactory<Erzeuger, String>("anmeldeName"));
		anmeldeNameColumn.setSortable(false);

		TableColumn<Erzeuger, String> passwortColumn = new TableColumn<>("Generiertes Passwort");
		passwortColumn.setCellValueFactory(
				new PropertyValueFactory<Erzeuger, String>("generiertesPasswort"));
		passwortColumn.setSortable(false);
		



		//		
		//		TableColumn<Erzeuger, String> laengeColumn = new TableColumn<>("Duration");
		//		laengeColumn.setCellValueFactory(
		//				new PropertyValueFactory<Erzeuger, String>("laenge"));
		//		laengeColumn.setSortable(false);
		grundColumn.prefWidthProperty().bind(widthProperty().multiply(0.3)); // 50% der Tabellenbreite
		anmeldeNameColumn.prefWidthProperty().bind(widthProperty().multiply(0.3)); // 50% der Tabellenbreite
		passwortColumn.prefWidthProperty().bind(widthProperty().multiply(0.4)); // 50% der Tabellenbreite


		getColumns().add(grundColumn);
		getColumns().add(anmeldeNameColumn);		
		getColumns().add(passwortColumn);
		//		getColumns().add(albumColumn);
		//		getColumns().add(laengeColumn);
		setEditable(false);
		refreshSongs(daten);
	}

	public PasswordTable() {
		// TODO Auto-generated constructor stub
	}

	/**
	 * Registers an event handler for mouse clicks on a table row
	 * @param handler
	 */
	public void setRowSelectionHandler(EventHandler<? super MouseEvent> handler) {
		setOnMouseClicked(handler);		
	}

	/**
	 * Redisplays the table after changes (entries, configuration) to the play list
	 */
	public void refreshSongs(LinkedList<Erzeuger> daten) {
		tableData.clear();
		tableData.setAll(daten);
		//		for (Erzeuger af : tableData) {
		//			String album = "";
		//			String laenge = "";

		//			if (af instanceof TaggedFile) {
		//				album = ((TaggedFile) af).getAlbum();
		//			}
		//			if (af instanceof SampledFile) {
		//				SampledFile sf = (SampledFile) af;
		//				laenge = sf.formatDuration();
		//			}
		//
		//			tableData.add(new Erzeuger(af.getWofür(), af.getGeneriertesPasswort()));
		//		}		
	}

	/**
	 * Selects audiofile "song" in the table
	 * @param song
	 */
	//	public void selectSong(Erzeuger song) {
	//		Erzeuger currentAudioFile = playList.currentAudioFile();
	//		int index = 0;
	//
	//		for (Erzeuger s : tableData) {
	//			if (s.getAudioFile() == currentAudioFile) {
	//				getSelectionModel().select(index);
	//			}
	//			++index;
	//		}
	//	}
}
