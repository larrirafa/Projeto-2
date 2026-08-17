/**
 *
 */
package br.com.rpires;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

/**
 * @author larri
 *
 */
@RunWith(Suite.class)
@Suite.SuiteClasses({ ClienteServiceTest.class, ClienteDAOTest.class,
	ProdutoServiceTest.class, ProdutoDAOTest.class,
	VendaDAOTest.class})
public class AllTests {

}
