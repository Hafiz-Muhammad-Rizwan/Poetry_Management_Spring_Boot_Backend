package com.example.PoetryManagement.DAO;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.PoetryManagement.DTO.BookDTO;
import com.example.PoetryManagement.DTO.LemmaContextDTO;
import com.example.PoetryManagement.DTO.LemmaDTO;
import com.example.PoetryManagement.DTO.PoemDTO;
import com.example.PoetryManagement.DTO.PoetDTO;
import com.example.PoetryManagement.DTO.RootContextDTO;
import com.example.PoetryManagement.DTO.RootDTO;
import com.example.PoetryManagement.DTO.TokenContextDTO;
import com.example.PoetryManagement.DTO.TokenDTO;
import com.example.PoetryManagement.DTO.UserDTO;
import com.example.PoetryManagement.DTO.VerseDTO;

@Service
public class DataAccessFacad implements IDataAccessFacad {
	
	@Autowired
	private IBookDAO bookDAO;
	@Autowired
	private IPoemDAO poemDAO;
	@Autowired
	private IPoetDAO poetDAO;
	@Autowired
	private IVerseDAO verseDAO;
	@Autowired
	private IUserDAO userDAO;
	@Autowired
	private IRootDAO rootDAO;
	@Autowired
	private ILemmaDAO lemmaDAO;
	@Autowired
	private ITokenDAO tokenDAO;
	
	@Override
    public boolean addBook(BookDTO book) {
		return bookDAO.addBook(book);
	}
	
	@Override
	public boolean updateBook(BookDTO book) {
		return bookDAO.updateBook(book);
	}
	@Override
	public boolean deleteBook(int bookId,Long userId) {
		return bookDAO.deleteBook(bookId,userId);
	}
	@Override
	public List<BookDTO> getBooks(Long userId) {
		return bookDAO.getBooks(userId);
	}
	@Override
	public boolean addPoem(PoemDTO poem) {
		return poemDAO.addPoem(poem);
	}
	@Override
	public boolean updatePoem(PoemDTO poem) {
		return poemDAO.updatePoem(poem);
	}
	@Override
	public boolean deletePoem(int PoemId,Long UserId) {
		return poemDAO.deletePoem(PoemId,UserId);
	}
	@Override
	public List<PoemDTO> getPoems(Long UserId) {
		return poemDAO.getPoems(UserId);
	}
	
	@Override
	public boolean addPoet(PoetDTO poet) {
		return poetDAO.addPoet(poet);
	}
	@Override
	public boolean updatePoet(PoetDTO poet) {
		return poetDAO.updatePoet(poet);
	}
	public boolean deletePoet(int PoetId,Long UserId) {
		return poetDAO.deletePoet(PoetId, UserId);
	}
	public List<PoetDTO> getPoets(Long UserId) {
		return poetDAO.getPoets(UserId);
	}
	
	public boolean addVerse(VerseDTO verse) {
		return verseDAO.addVerse(verse);
	}
	public boolean updateVerse(VerseDTO verse) {
		return verseDAO.updateVerse(verse);
	}
	public boolean deleteVerse(int verseId,Long UserId) {
		return verseDAO.deleteVerse(verseId,UserId);
	}
	public List<VerseDTO> getVerses(Long UserId) {
		return verseDAO.getVerses(UserId);
	}
	public VerseDTO getVerseById(int verseId,Long UserId) {
		return verseDAO.getVerseById(verseId,UserId);
	}
	public List<VerseDTO> getVersesByPoemId(int PoemId,Long UserId) {
		return verseDAO.getVersesByPoemId(PoemId,UserId);
	}
	
	
	public boolean addUser(UserDTO user) {
		return userDAO.addUser(user);
	}
	public boolean updateUser(UserDTO user) {
		return userDAO.updateUser(user);
	}
	public boolean deleteUser(Long userId) {
		return userDAO.deleteUser(userId);
	}
	public List<UserDTO> getUsers(){
		
		return userDAO.getUsers();
	}
	public boolean checkByUsername(String username) {
		return userDAO.checkByUsername(username);
	}
	public boolean validateUser(String username, String password) {
		return userDAO.validateUser(username, password);
	}

	public UserTable findByUsername(String username) {
		return userDAO.findByUsername(username);
	}

	// Root DAO methods
	@Override
	public boolean addRoot(RootDTO root) {
		return rootDAO.addRoot(root);
	}

	@Override
	public RootDTO getRootById(int rootId) {
		return rootDAO.getRootById(rootId);
	}

	@Override
	public RootDTO getRootByText(String rootText, Long userId) {
		return rootDAO.getRootByText(rootText, userId);
	}

	@Override
	public List<RootContextDTO> getRootsByUserId(Long userId) {
		return rootDAO.getRootsByUserId(userId);
	}

	// Lemma DAO methods
	@Override
	public boolean addLemma(LemmaDTO lemma) {
		return lemmaDAO.addLemma(lemma);
	}

	@Override
	public LemmaDTO getLemmaById(int lemmaId) {
		return lemmaDAO.getLemmaById(lemmaId);
	}

	@Override
	public LemmaDTO getLemmaByTextAndRoot(String lemmaText, int rootId, Long userId) {
		return lemmaDAO.getLemmaByTextAndRoot(lemmaText, rootId, userId);
	}

	@Override
	public List<LemmaDTO> getLemmasByRootId(int rootId, Long userId) {
		return lemmaDAO.getLemmasByRootId(rootId, userId);
	}

	@Override
	public List<LemmaContextDTO> getLemmasByUserId(Long userId) {
		return lemmaDAO.getLemmasByUserId(userId);
	}

	// Token DAO methods
	@Override
	public boolean addToken(TokenDTO token) {
		return tokenDAO.addToken(token);
	}

	
	@Override
	public TokenDTO getTokenByTextAndLemma(String tokenText, int lemmaId, Long userId) {
		return tokenDAO.getTokenByTextAndLemma(tokenText, lemmaId, userId);
	}

	@Override
	public List<TokenDTO> getTokensByVerseId(int verseId, Long userId) {
		return tokenDAO.getTokensByVerseId(verseId, userId);
	}

	@Override
	public List<TokenContextDTO> getTokensByUserId(Long userId) {
		return tokenDAO.getTokensByUserId(userId);
	}

	@Override
	public boolean linkTokenToVerse(int verseId, int tokenId) {
		return tokenDAO.linkTokenToVerse(verseId, tokenId);
	}
}
