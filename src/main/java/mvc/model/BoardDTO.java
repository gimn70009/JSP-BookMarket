package mvc.model;

public class BoardDTO {
	private int num;
	private String id;
	private String name;
	private String subject;
	private String content;
	private String regist_day;
	private int hit;
	private String ip;
	
	private String passwd;
	private int parentNum;
	private int groupNum;
	private int replyStep;
	private int replyDepth;

	public BoardDTO() {
		super();		
	}

	public int getNum() {
		return num;
	}

	public void setNum(int num) {
		this.num = num;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public String getRegist_day() {
		return regist_day;
	}

	public void setRegist_day(String regist_day) {
		this.regist_day = regist_day;
	}

	public int getHit() {
		return hit;
	}

	public void setHit(int hit) {
		this.hit = hit;
	}

	public String getIp() {
		return ip;
	}

	public void setIp(String ip) {
		this.ip = ip;
	}
	
	public String getPasswd() {
	    return passwd;
	}

	public void setPasswd(String passwd) {
	    this.passwd = passwd;
	}

	public int getParentNum() {
	    return parentNum;
	}

	public void setParentNum(int parentNum) {
	    this.parentNum = parentNum;
	}

	public int getGroupNum() {
	    return groupNum;
	}

	public void setGroupNum(int groupNum) {
	    this.groupNum = groupNum;
	}

	public int getReplyStep() {
	    return replyStep;
	}

	public void setReplyStep(int replyStep) {
	    this.replyStep = replyStep;
	}

	public int getReplyDepth() {
	    return replyDepth;
	}

	public void setReplyDepth(int replyDepth) {
	    this.replyDepth = replyDepth;
	}

}
