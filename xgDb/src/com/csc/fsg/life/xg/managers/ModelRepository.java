package com.csc.fsg.life.xg.managers;

import java.io.*;
import java.util.*;

import javax.swing.tree.DefaultTreeModel;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.serverutils.FileUtil;
import com.csc.fsg.life.xg.serverutils.Serialize;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;
import com.csc.fsg.life.xg.treemodels.*;
import com.csc.fsg.life.xg.treemodels.copybook.CopyBook;
import com.csc.fsg.life.xg.treemodels.schema.Schema;
import com.csc.fsg.life.xg.treenodes.schema.*;

/**
 * @author mgandham
 */

public class ModelRepository {

	private static final Log log = LogFactory.getLog(ModelRepository.class);
	private static Hashtable<String, RootTypeNode> schemaRepository = new Hashtable<String, RootTypeNode>();

	/**
	 * @param source
	 * @param useCache
	 * @param envKey
	 * @return
	 */
	public static Object getSerializedTreeModel(Object source,
			boolean useCache, String envKey) {
		try {
			EnvironmentInitializer env = EnvironmentInitializer.getInstance(envKey);
			if (source instanceof Schema) {
				Schema schemaObj = (Schema) source;
				String name = schemaObj.getName();
				// TODO - Do i need get the path from env initializer,
				// multienvironment
				// File f = new File(env.getXsdDir(), name);
				File f = new File(name);
				name = f.getName();
				String root = schemaObj.getRoot();
				String key = envKey + "-" + schemaObj.getSystem() + "-" + name
						+ "-" + root;

				if (useCache) {
					if (schemaRepository.containsKey(key)) {
						log.info("Schema model obtained from the memory cache ");
						return schemaRepository.get(key);
					}
				}

				// TODO - should it be schema-root or envKey-schema-root
				String schemaFile = name + "-" + root;

				File schema = new File(env.getXsdDir() + schemaObj.getSystem(),
						schemaFile + ".xml");
				if (schema.exists()) {
					// Read the XML file.
					BaseTypeNodeSerializer ser = new BaseTypeNodeSerializer();
					String xml = getFileXML(schema);
					RootTypeNode rootNode = ser.parse(xml);

					if (useCache) {
						schemaRepository.put(key, rootNode);
					}

					log.info("Schema model obtained from the deserialized version "
							+ schema.getAbsolutePath());
					return rootNode;
				}
			} else if (source instanceof CopyBook) {
				String name = ((CopyBook) source).getName();
				String system = ((CopyBook) source).getSystem();

				String key = name + "-" + system;

				File copyBook = new File(env.getCopybookDir() + system, key);
				if (copyBook.exists()) {
					Object cpyObj = Serialize.read(copyBook);
					if (cpyObj != null) {
						log.info("Copybook model obtained from the deserialized version "
								+ copyBook.getAbsolutePath());
						return cpyObj;
					}
				}
			}
		} catch (Exception e) {
			log.error("Failed to get Serialized Tree Model", e);
		}
		return null;
	}

	/**
	 * @param schemaFileName
	 * @param envKey
	 * @return
	 */
	public static List<String> getSchemaRootList(String schemaFileName,
			String envKey, String system) {
		File bf = new File(schemaFileName);
		String name = bf.getName();

		File f = getRootFile(name, EnvironmentInitializer.getInstance(envKey), system);
		// If it exists read the file and return the list
		if (f.exists()) {
			LineNumberReader reader = null;
			try {
				List<String> roots = new ArrayList<String>();
				reader = new LineNumberReader(new FileReader(f));
				String nextLine = reader.readLine();
				for (; nextLine != null; nextLine = reader.readLine()) {
					nextLine = nextLine.trim();
					if (nextLine.length() == 0)
						continue;
					roots.add(nextLine);
				}
				return roots;
			} catch (IOException e) {
				log.error("Failed to get Schema Root List", e);
			} finally {
				try {
					FileUtil.safeClose(reader);
				} catch (IOException ioe) {
					log.error("Failed to close the reader", ioe);
				}
			}
		}
		return null;
	}

	/**
	 * @param f
	 * @return
	 * @throws IOException
	 */
	private static String getFileXML(File f) throws IOException {
		InputStream in = null;
		try {
			in = new FileInputStream(f);

			// Read until end of stream is reached
			byte[] b = new byte[1024];
			int total = 0;
			int len = 0;
			while ((len = in.read(b, total, b.length - total)) != -1) {
				total += len;
				if (total >= b.length) {
					byte[] tmp = new byte[total * 2];
					System.arraycopy(b, 0, tmp, 0, total);
					b = tmp;
				}
			}

			// Trim array to correct size, if necessary
			if (total != b.length) {
				byte[] tmp = new byte[total];
				System.arraycopy(b, 0, tmp, 0, total);
				b = tmp;
			}
			return new String(b);
		} finally {
			FileUtil.safeClose(in);
		}
	}

	// TODO These methods need to be re-worked. DO NOT DELETE

	// public static void storeSerializedTNT(Object tree, String envKey) {
	// try {
	// EnvironmentInitializer env = EnvironmentInitializer.getInstance(envKey);
	// Object source = ((TemplateNodeTree) tree).getCopyBook();
	// String name = ((CopyBook) source).getName();
	// String system = ((CopyBook) source).getSystem();
	//
	// String key = name + "-" + system;
	// File tnt = new File(env.getTntDir(), key);
	//
	// // tntRepository.put(key,tree);
	// Serialize.write(tnt, tree);
	// } catch (Exception e) {
	// log.info("storeSerializedTNT() :" + e.getMessage());
	// e.printStackTrace();
	// }
	// }
	//
	// public static Object getSerializedTNT(Object source, String envKey) {
	// try {
	// EnvironmentInitializer env = EnvironmentInitializer.getInstance(envKey);
	// CopyBook cpBook = (CopyBook) source;
	// String name = cpBook.getName();
	// String system = cpBook.getSystem();
	//
	// String key = name + "-" + system;
	//
	// // if( cpBook.getOccurenceIndex() <= 0 && tntRepository.containsKey(
	// // key ) ){
	// // TemplateNodeTree tnt = (TemplateNodeTree )tntRepository.get( key
	// // );
	// // tnt.getNode().clearData();
	// // return tnt;
	// // }
	//
	// File tnt = new File(env.getTntDir(), key);
	// if (tnt.exists()) {
	// Object tntObj = Serialize.read(tnt);
	// if (tntObj != null) {
	// // tntRepository.put(key,tntObj);
	// System.out
	// .println("\tTNT model obtained from the repository "
	// + env.getTntDir());
	// }
	// return tntObj;
	// }
	// } catch (Exception e) {
	// log.info("getSerializedTNT :" + e.getMessage());
	// }
	// return null;
	// }

	/**
	 * @param model
	 * @param envKey
	 */
	public static void storeSerializedTreeModel(Object model, String envKey) {

		BufferedWriter writer = null;
		try {
			EnvironmentInitializer env = EnvironmentInitializer.getInstance(envKey);
			Object source = ((ITreeModel) model).getUserObject();
			if (source instanceof Schema) {
				Schema schema = (Schema) source;
				String name = schema.getName();
				File f = new File(name);
				name = f.getName();
				String root = schema.getRoot();
				String key = name + "-" + root + ".xml";

				File schemaObjDir = new File(env.getXsdDir()
						+ schema.getSystem());
				schemaObjDir.mkdirs();
				File schemaFile = new File(schemaObjDir, key);
				log.info("Serializing file: " + schemaFile);

				// Get the XML for the node tree.
				ValueMutableTreeNode rootNode = (ValueMutableTreeNode) ((DefaultTreeModel) model).getRoot();
				BaseTypeNodeSerializer ser = new BaseTypeNodeSerializer();
				String nodeXML = ser.serialize(rootNode.getTNode());

				// Write out unzipped.
				writer = new BufferedWriter(new FileWriter(
						schemaFile));
				writer.write(nodeXML, 0, nodeXML.length());
			} else if (source instanceof CopyBook) {
				String name = ((CopyBook) source).getName();
				String system = ((CopyBook) source).getSystem();
				String key = name + "-" + system;
				File cbObjFolder = new File(env.getCopybookDir() + system);
				cbObjFolder.mkdirs();
				File copyBook = new File(cbObjFolder, key);
				Serialize.write(copyBook, model);
			}
		} catch (Exception e) {
			log.error("Failed to store the Serialized Tree Model", e);
		} finally {
			
			try {
				FileUtil.safeClose(writer);
			} catch (IOException e) {
				log.error("Failed to close the writer.", e);
			}
		}
	}

	/**
	 * @param schemaFileName
	 * @param roots
	 * @param envKey
	 */
	public static void storeRoots(String schemaFileName, List<String> roots,
			String envKey, String system) {

		EnvironmentInitializer env = EnvironmentInitializer.getInstance(envKey);
		File rootsDir = new File(env.getXsdDir() + system);

		File schemaFile = new File(rootsDir, schemaFileName);
		schemaFile.mkdirs();
		String name = schemaFile.getName();
		File rootFile = getRootFile(name, env, system);

		// Build a string buffer of the roots.
		StringBuffer buf = new StringBuffer();
		int count = 0;
		for (Iterator<String> itt = roots.iterator(); itt.hasNext(); count++) {
			String nextRoot = itt.next();
			if (count != 0)
				buf.append("\n");
			buf.append(nextRoot);
		}

		BufferedWriter writer = null;
		try {
			writer = new BufferedWriter(new FileWriter(rootFile));
			writer.write(buf.toString(), 0, buf.length());
		} catch (IOException ioe) {
			log.error("Failed to store the Schema Roots", ioe);
		} finally {
			
			try {
				FileUtil.safeClose(writer);
			} catch (IOException e) {
				log.error("Failed to close the writer.", e);
			}
		}
	}

	/**
	 * @param schemaFileName
	 * @param env
	 * @return
	 */
	private static File getRootFile(String schemaFileName,
			EnvironmentInitializer env, String system) {
		String name = schemaFileName + ".Roots";
		File f = new File(env.getXsdDir() + system + File.separator, name);
		log.info("getRootFile: " + f);
		return f;
	}
}
