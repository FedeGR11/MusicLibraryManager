package finalproject.Suites;

import org.junit.platform.suite.api.IncludeTags;
import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

import finalproject.AlbumTest;
import finalproject.ArtistTest;


@Suite
@SelectClasses({AlbumTest.class, ArtistTest.class})
@IncludeTags("regression")
public class RegressionTest {

}