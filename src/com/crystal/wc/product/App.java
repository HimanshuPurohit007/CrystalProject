
import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;
import java.io.File;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
public class App {

	public static String localPath;
	public static String fileName;
	public static  String sftpPath;

	public static void main(String[] args) throws ParseException {

		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");  
		Date date = new Date();  
		String date1 = formatter.format(date);
		System.out.println(formatter.format(date));    


		String path = "E:\\ECommerceImages\\";  
		// creating a file object  
		File fObj = new File(path); 
		File filesList[] = fObj.listFiles();


		String sftpHost = "crycsftp";  //then try "crycsftp" and then try "100.66.16.6"
		int sftpPort = 22;
		String sftpUser = "ftpusrweb";
		String sftpPassword = "sh4r3D4t42";

		try {

			JSch jsch = new JSch();
			Session session = jsch.getSession(sftpUser, sftpHost, sftpPort);

			java.util.Properties config = new java.util.Properties();
			config.put("compression.s2c", "zlib,none");
			config.put("compression.c2c", "zlib,none");
			session.setConfig(config);

			session.setConfig("StrictHostKeyChecking", "no");
			session.setPassword(sftpPassword);
			System.out.println("Connecting------");
			session.setTimeout(200000);
			session.connect();
			System.out.println("Established Session");

			System.out.println("2. Connecting SFTP channel");            
			Channel channel = session.openChannel("sftp");
			ChannelSftp sftpChannel = (ChannelSftp) channel;			
			sftpChannel.connect();
			System.out.println("Opened sftp Channel");

			//copying the file
			System.out.println("Copying file to Host");

			for(File file : filesList) {
				System.out.println("File name: "+file.getName());
				String date2 = formatter.format(file.lastModified());
				Date date11 = formatter.parse(date1);  
				Date date12 = formatter.parse(date2);
				Boolean bool1 = date11.equals(date12);  
				System.out.println("bool1------->"+bool1);
				System.out.println("GFG.java modified date is : "+ formatter.format(file.lastModified()));
				if(bool1) {
					System.out.println("yes we are in if condition");
					localPath = "E:\\ECommerceImages\\" ;
					fileName =  file.getName();
					sftpPath = "/E:/SFTP/Ecommerce/" + file.getName();

					sftpChannel.put(localPath+"/"+fileName, sftpPath);
				} else {
					System.out.println("we are in else condition ");

				}
			}

			System.out.println("Copied file to Host");

			sftpChannel.disconnect();
			session.disconnect();

			System.out.println("Disconnected from sftp");



		} catch(Exception e){
			System.out.println("Error: " + e.getMessage());
			e.printStackTrace();}
	}


}
