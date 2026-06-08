package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import test.BaseTestcucu;

public class Hookcucu extends BaseTestcucu
{
	@Before
	public void start()
	{
		setup();
	}
	@After
	public void end()
	{
		tearDown();
	}

}
