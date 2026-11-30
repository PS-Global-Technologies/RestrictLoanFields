package com.psg.liq.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import com.misys.liq.bm.desktopcore.main.cdt.comment.Comment;

public class CommentComparator {

	/** Copy any iterable (e.g. StSortedCollection) into a plain List. */
	private static List<Comment> toList(Iterable<?> source) {
		List<Comment> list = new ArrayList<>();
		if (source != null) {
			for (Object o : source) {
				list.add((Comment) o);
			}
		}
		return list;
	}

	/** Same comments, order ignored. Requires Comment.equals()/hashCode(). */
	public static boolean sameComments(Iterable<?> txComments, List<Comment> facilityComments) {
		List<Comment> a = toList(txComments);
		List<Comment> b = facilityComments == null ? new ArrayList<>() : new ArrayList<>(facilityComments);

		return a.size() == b.size() && a.containsAll(b) && b.containsAll(a);
	}

	/** Same comments, same order. */
	public static boolean sameCommentsInOrder(Iterable<?> txComments, List<Comment> facilityComments) {
		List<Comment> a = toList(txComments);
		List<Comment> b = facilityComments == null ? new ArrayList<>() : new ArrayList<>(facilityComments);
		return a.equals(b);
	}

	/** Use this if Comment has no equals(): compare by a key such as id. */
	public static boolean sameCommentsById(Iterable<?> txComments, List<Comment> facilityComments) {
		Set<String> a = toList(txComments).stream().map(Comment::getId).collect(Collectors.toSet());
		Set<String> b = (facilityComments == null ? new ArrayList<Comment>() : facilityComments).stream()
				.map(Comment::getId).collect(Collectors.toSet());
		return a.equals(b);
	}

	/** Which comments differ. */
	public static void printDifferences(Iterable<?> txComments, List<Comment> facilityComments) {
		List<Comment> a = toList(txComments);
		List<Comment> b = facilityComments == null ? new ArrayList<>() : new ArrayList<>(facilityComments);

		List<Comment> onlyInTx = new ArrayList<>(a);
		onlyInTx.removeAll(b);

		List<Comment> onlyInFacility = new ArrayList<>(b);
		onlyInFacility.removeAll(a);

		System.out.println("Only in transaction: " + onlyInTx);
		System.out.println("Only in facility:    " + onlyInFacility);
	}

}
