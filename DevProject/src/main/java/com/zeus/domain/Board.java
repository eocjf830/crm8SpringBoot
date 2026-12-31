package com.zeus.domain;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

public class Board implements Comparable<Board>, Serializable {
	// 멤변(인멤,정멤,(인상수,정상수:명시적초기값)
	private static final long serialVersionUID = 1L;
	private int postId;
	private int authorId;
	private String title;
	private String content;
	private int viewConut;
	private int likeCount;
	private Date createAt;

	// 생성자(디생,매생,this통합,부모생성자책임), (static블럭)
	public Board() {
		this(0, 0, null, null);
	}

	public Board(int postId, int authorId, String title, String content) {
		super();
		this.postId = postId;
		this.authorId = authorId;
		this.title = title;
		this.content = content;
		this.createAt = new Date();
	}

	// 멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))
	public int getPostId() {
		return postId;
	}

	public void setPostId(int postId) {
		this.postId = postId;
	}

	public int getAuthorId() {
		return authorId;
	}

	public void setAuthorId(int authorId) {
		this.authorId = authorId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public int getViewConut() {
		return viewConut;
	}

	public void setViewConut(int viewConut) {
		this.viewConut = viewConut;
	}

	public int getLikeCount() {
		return likeCount;
	}

	public void setLikeCount(int likeCount) {
		this.likeCount = likeCount;
	}

	public Date getCreateAt() {
		return createAt;
	}

	public void setCreateAt(Date createAt) {
		this.createAt = createAt;
	}

	@Override
	public int hashCode() {
		return Objects.hash(postId);
	}

	@Override
	public boolean equals(Object obj) {
		if (!(obj instanceof Board)) {
			return false;
		}
		Board borard = (Board) obj;
		return this.postId == borard.postId;
	}

	@Override
	public int compareTo(Board board) {
		return this.postId - board.postId;
	}

	@Override
	public String toString() {
		return "Borard [postId=" + postId + ", authorId=" + authorId + ", title=" + title + ", content=" + content
				+ ", viewConut=" + viewConut + ", likeCount=" + likeCount + ", createAt=" + createAt + "]";
	}

	// 이너클래스(인스턴스 이너클래스, 정적 이너클래스, 지역 이너클래스)
	// 이너인터페이스(정적 이너인터페이스)
	// 멤변(정적멤버상수:명시적초기값)
	// 생성자없음(힙영역 객체를 만들수 없다)
	// 멤함(추상메소드,디폴트메서드, 정적메소드)
}
