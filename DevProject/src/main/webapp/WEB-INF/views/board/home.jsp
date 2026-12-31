<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>Board Home</h1>
	<form action="/board/read/100" method="get">
		<h1> <input type="submit" value="/board/read/100 get방식" style = "font-size:2rem"></h1>
	</form>
	
	<form action="/board/read/1000" method="post">
		<h1> <input type="submit" value="/board/read/1000 get방식" style = "font-size:2rem"></h1>
	</form>
	
	<form action="/board/boardRead" method="get">
		당신이 읽고자하는 게시판번호 : <input type="text" name="boardNo"> <br>
		<h1> <input type="submit" value="/board/boardRead get방식" style = "font-size:2rem"></h1>
	</form>
	
	<form action="/board/boardRead" method="post">
		당신이 읽고자하는 게시판번호 : <input type="text" name="boardNo"> <br>
		<h1> <input type="submit" value="/board/boardRead post방식" style = "font-size:2rem"></h1>
	</form>
	
	<form action="/board/boardReadParam" method="get">
		<input type="submit" name="boardNo"  value="/board/boardRead get방식" style = "font-size:2rem">
	</form>
	
	<div>
		<a href="/board/boardReadParam?boardNo">게시판읽어오기(boardNo)</a> <br>
		<a href="/board/boardReadParam?boardNo1">게시판읽어오기(boardNo1)</a>
	</div>
	
</body>
</html>