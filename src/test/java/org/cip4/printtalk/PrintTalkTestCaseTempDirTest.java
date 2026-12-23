package org.cip4.printtalk;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileTime;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class PrintTalkTestCaseTempDirTest extends PrintTalkTestCase
{
	@TempDir
	Path tempDir;

	@Test
	void testProcessTempDirShape()
	{
		assertTrue(sm_dirTestDataTemp.endsWith(File.separator));
		assertTrue(sm_dirTestDataTemp.startsWith(getTempBaseDirForTest()));
		assertTrue(sm_dirTestDataTemp.contains(getProcessDirPrefixForTest()));
	}

	@Test
	void testCleanupDeletesWholeBaseWhenStale() throws IOException
	{
		final Path tempBasePath = Files.createDirectory(tempDir.resolve("temp-base"));
		final File tempBase = tempBasePath.toFile();
		final long now = System.currentTimeMillis();
		final File currentProcessDir = createProcessDir(tempBase, ProcessHandle.current().pid(), now, "current.txt");
		final File foreignProcessDir = createProcessDir(tempBase, ProcessHandle.current().pid() + 100_000L, now - 1_000L, "foreign.txt");
		Files.setLastModifiedTime(tempBase.toPath(), FileTime.fromMillis(now - 3_700_000L));

		cleanupStaleProcessTempDirectoriesForTest(tempBasePath, now);

		assertTrue(Files.isDirectory(tempDir));
		assertFalse(tempBase.exists());
		assertFalse(currentProcessDir.exists());
		assertFalse(foreignProcessDir.exists());
	}

	@Test
	void testCleanupKeepsFreshBaseAndPerProcessDirs() throws IOException
	{
		final Path tempBasePath = Files.createDirectory(tempDir.resolve("temp-base-fresh"));
		final File tempBase = tempBasePath.toFile();
		final long now = System.currentTimeMillis();
		final File currentProcessDir = createProcessDir(tempBase, ProcessHandle.current().pid(), now, "current.txt");
		final File foreignProcessDir = createProcessDir(tempBase, ProcessHandle.current().pid() + 100_000L, now - 1_000L, "foreign.txt");
		Files.setLastModifiedTime(tempBase.toPath(), FileTime.fromMillis(now - 300_000L));

		cleanupStaleProcessTempDirectoriesForTest(tempBasePath, now);

		assertTrue(Files.isDirectory(tempDir));
		assertTrue(tempBase.isDirectory());
		assertTrue(currentProcessDir.isDirectory());
		assertTrue(foreignProcessDir.isDirectory());
	}

	private File createProcessDir(final File baseDir, final long pid, final long startMillis, final String marker) throws IOException
	{
		final File dir = new File(baseDir, getProcessDirPrefixForTest() + pid + "-" + startMillis);
		assertTrue(dir.mkdirs() || dir.isDirectory());
		assertTrue(new File(dir, marker).createNewFile());
		return dir;
	}
}
