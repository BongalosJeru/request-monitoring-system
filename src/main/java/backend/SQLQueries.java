package backend;

public class SQLQueries {
    
    //submitrequestform
    public static final String INSERT_SERVICE_REQUEST = 
        "INSERT INTO service_requests (requester_name, service_type, description, date_needed, status) " +
        "VALUES (?, ?, ?, ?, ?)";
    
    //userdao
    public static final String VALIDATE_LOGIN_WITH_NAME = 
        "SELECT name, role FROM users WHERE username = ? AND password = ?";

    //updaterequest
    public static final String SHOW_TABLE_REQUESTS = 
            "SELECT request_id, requester_name, service_type, date_needed, requested_date, status " +
            "FROM service_requests WHERE is_active = 1";
    
    //edirequestform
    public static final String UPDATE_SERVICE_REQUEST_IF_PENDING_OR_NULL = 
        "UPDATE service_requests SET service_type = ?, date_needed = ? WHERE request_id = ? AND status = 'Pending' AND (notes IS NULL OR notes = '')";
    
    // SQL query for updating rejected service request
    public static final String UPDATE_SERVICE_REQUEST_IF_REJECTED =
        "UPDATE service_requests SET service_type = ?, date_needed = ?, status = 'Pending' WHERE request_id = ?";


    
    //managerequest
    public static final String GET_ALL_REQUESTS = 
        "SELECT request_id, requester_name, service_type, requested_date, date_needed, status FROM service_requests ORDER BY request_id DESC";

    
    //rejectrequestbutton_managerequest
    public static final String REJECT_REQUEST = 
        "UPDATE service_requests SET status = 'Rejected' WHERE request_id = ?";
    
    ///when rejected
    public static final String INSERT_NOTE = 
        "INSERT INTO request_notes (request_id, note_text, noted_by) VALUES (?, ?, ?)";

    
     //approverequestbutton_managerequest
    public static final String APPROVE_REQUEST = 
        "UPDATE service_requests SET status = 'Approved' WHERE request_id = ?";
    
    
    //addnotes1
    public static final String CHECK_REQUEST_EXISTS = 
        "SELECT COUNT(*) FROM service_requests WHERE request_id = ?";
    
    //update_addnotes1
    public static final String UPDATE_NOTES = 
        "UPDATE service_requests SET notes = ?, review_date = CURRENT_TIMESTAMP WHERE request_id = ?";
    
    //insert_addnotes1
    public static final String INSERT_NOTE_HISTORY = 
        "INSERT INTO request_notes (request_id, note_text, noted_by) VALUES (?, ?, ?)";
    
    
    //viewnoteshistory
    public static final String LOAD_NOTES_HISTORY = 
        "SELECT * FROM request_notes WHERE request_id = ?";
    
    //delete_viewnoteshistory
    public static final String DELETE_NOTE = 
        "DELETE FROM request_notes WHERE note_id = ?";
    
    
    
    public static final String GET_REQUESTS_FOR_DEPARTMENT_STAFF =
        "SELECT request_id, requester_name, service_type, requested_date, date_needed, status " +
        "FROM service_requests WHERE status IN ('Pending', 'Rejected', 'Final Approved')";

    public static final String GET_REQUESTS_FOR_GENERAL_SERVICES =
        "SELECT request_id, requester_name, service_type, requested_date, date_needed, status " +
        "FROM service_requests WHERE status IN ('Pending', 'Approved', 'Final Approved')";

    public static final String GET_REQUESTS_FOR_HEAD =
        "SELECT request_id, requester_name, service_type, requested_date, date_needed, status " +
        "FROM service_requests WHERE status = 'Approved'";

}