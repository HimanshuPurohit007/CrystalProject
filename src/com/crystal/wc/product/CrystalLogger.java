 package com.crystal.wc.product;


	
	import java.io.File;
	import java.util.Calendar;
	import org.apache.log4j.FileAppender;
	import org.apache.log4j.Level;
	import org.apache.log4j.LogManager;
	import org.apache.log4j.Logger;
	import org.apache.log4j.PatternLayout;



	import wt.util.WTProperties;
	
public class CrystalLogger extends Logger{

		private static String WT_HOME;
		private static String LOG_DIR_PATH;

		static {

			try {
				WT_HOME = WTProperties.getLocalProperties().getProperty("wt.home");
				String LOG_EXPORT_DIR = "E://ECommerceImages//";
				LOG_DIR_PATH = WT_HOME + LOG_EXPORT_DIR;
				System.out.println("CreateLog - LOG_DIR_PATH -----> " + LOG_DIR_PATH);
			} catch (Throwable throwable) {
				throw new ExceptionInInitializerError(throwable);
			}
		}

		protected CrystalLogger(String name) {
			super(name);
		}

		/**
		 * Gets the logger
		 * 
		 * @param className
		 * @param logFileName
		 * @param info
		 * @return
		 */
		public static final Logger getLogger(final String className, final String logFileName, final java.lang.System.Logger.Level info) {

			final File file = new File(LOG_DIR_PATH);
			if (!file.exists()) {
				file.mkdirs();
			}
			final Logger myLogger = LogManager.getLogger(className);
			final String pattern = "%m%n";
			FileAppender appender = null;

			if (logFileName != null) {
				try {
					final Calendar cal = Calendar.getInstance();
					final String dateAndTimeString = Integer.toString(cal.get(Calendar.MONTH) + 1)
							+ Integer.toString(cal.get(Calendar.DAY_OF_MONTH))
							+ Integer.toString(cal.get(Calendar.YEAR))
							+"_"	
							+ Integer.toString(cal.get(Calendar.HOUR_OF_DAY))
							+ Integer.toString(cal.get(Calendar.MINUTE))
							+ Integer.toString(cal.get(Calendar.SECOND));  
					appender = new FileAppender(new PatternLayout(pattern), LOG_DIR_PATH + logFileName + dateAndTimeString + ".log", true);

				} catch (final Exception e) {
					e.printStackTrace();
					System.out.println("CreateLog : getLogger - ERROR creating log file -----> " + e.getMessage());
				}
			}

			myLogger.addAppender(appender);
			myLogger.setLevel(info);
			return myLogger;
		}

	}

