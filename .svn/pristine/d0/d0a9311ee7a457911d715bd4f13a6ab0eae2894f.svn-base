package com.csc.fsg.life.xg.dbtable;

import java.util.ArrayList;
import java.util.List;

import com.csc.fsg.life.xg.utils.Tokenizer;

public class MapSource {

	private Integer id;
	private Integer mapId;
	private DataSource dataSrc;
	private String type;
	private String sequence;
	private int occurenceCount = 0;
	public static final String PIPE = "|";
	public static final String SOURCE_SIDE = "S";
	public static final String DESTINATION_SIDE = "D";

	public MapSource() {
		super();
	}

	public DataSource getDataSrc() {
		return dataSrc;
	}

	public Integer getId() {
		return id;
	}

	public Integer getMapId() {
		return mapId;
	}

	public String getSequence() {
		return sequence;
	}

	public String getType() {
		return type;
	}

	public void setDataSrc(DataSource dataSrc) {
		this.dataSrc = dataSrc;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public void setMapId(Integer mapId) {
		this.mapId = mapId;
	}

	public void setSequence(String sequence) {
		this.sequence = sequence;
		occurenceCount = new Tokenizer(sequence, PIPE).countTokens();
	}

	public void setType(String type) {
		this.type = type;
	}

	public void addToSequence(String occurence) {
		if (getSequence() != null) {
			if (!getOccurenceList().contains(occurence)) {
				sequence = sequence + PIPE + occurence;
				incrementOccuenceCount();
			}
		} else {
			sequence = occurence;
			incrementOccuenceCount();
		}
	}

	public void deleteSequence(String occurence) {

		int occ = -1;

		if (getSequence() != null) {
			occ = sequence.indexOf(occurence);
			if (occ != -1)
				return;

			if (occ != 0)
				sequence = sequence.substring(0, occ)
						+ sequence.substring(occ + 2);
			else
				sequence = sequence.substring(2);

			decrementOccuenceCount();
		}
	}

	public void incrementOccuenceCount() {
		occurenceCount++;
	}

	public void decrementOccuenceCount() {
		occurenceCount--;
	}

	public int getOccurenceCount() {
		return occurenceCount;
	}

	public List<String> getOccurenceList() {
		List<String> list = new ArrayList<String>();
		Tokenizer tokenizer = new Tokenizer(sequence, PIPE);
		while (tokenizer.hasMoreTokens())
			list.add(tokenizer.nextToken());
		return list;
	}
}
