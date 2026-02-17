000100*& DOS 01
000200*01  COVERAGE-COMMISSION-RECORD.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* V-D410   7962  2006  FIX STRUCTURE AND RELATIONSHIP OF FIELDS  * V-D410
000900*                      FLAT-EXTRA-COMMISSION-CDES AND            * V-D410
001000*                      FLAT-EXTRA-COMMISSION-CODE (X) SO THEY ARE* V-D410
001010*                      AS INTENDED.  THIS RESOLVES PROBLEM WHERE * V-D410
001020*                      THE VALUES IN FLAT-EXTRA-COMMISSION-CODE  * V-D410
001030*                      (X) ARE NOT BEING ESTABLISHED ON THE      * V-D410
001040*                      COVCOMM DATABASE TABLE.                   * V-D410
001041* NBA137   7962  2006  AGENT ADVANCE MODIFICATION                * NBA137
      * ENH905   2135  2008  ENHANCED LICENSE AND APPOINTMENT          * ENH905
F55964* 55964  CNO4ZK  2022  DSS-F CYCLE CONSOLIDATION                 *
001050*================================================================*
001100     05  COVERAGE-COMMISSION-KEY.
001200         10  COMPANY-CODE                  PIC X(03).
001300         10  POLICY-NUMBER                 PIC X(15).
001400         10  COVERAGE-QUALIFIER            PIC X(40).
001410         10  COVERAGE-QUALIFIER-R REDEFINES                        NBA137
001420             COVERAGE-QUALIFIER.                                   NBA137
001430             15  FILLER                    PIC X(39).              NBA137
001440             15  COVERAGE-QUALIFIER-FORMAT PIC X(01).              NBA137
001450                 88  STANDARD-CQ-FORMAT    VALUE 'A'.              NBA137
001460                 88  PLAN-TYPE-NODIRID-CQ-FORMAT                   NBA137
001470                                           VALUE 'B'.              NBA137
001480                 88  FUTURE-CQ-FORMAT      VALUES 'C' THRU 'Z'.    NBA137
001500     05  LAST-CHANGE-OPERATOR              PIC X(08).
001600     05  LAST-CHANGE-DATE.
001700         10  LAST-CHANGE-YYYY              PIC 9(04).
001800         10  LAST-CHANGE-MM                PIC 9(02).
001900         10  LAST-CHANGE-DD                PIC 9(02).
001910     05  LAST-CHANGE-DATE-R                REDEFINES
001920         LAST-CHANGE-DATE                  PIC 9(08).
002000     05  COVERAGE-PHASE                    PIC X(02).
002100     05  COVERAGE-TYPE                     PIC X(02).
002200     05  STATUS-CODE                       PIC X(01).
002300         88  ACTIVE-STATUS                     VALUE 'A'.
002400         88  SUBMIT-ADVANCE-STATUS             VALUE 'S'.
002500         88  TERMINATED-STATUS                 VALUE 'T'.
002600     05  STATUS-DATE.
002700         10  STATUS-YYYY                   PIC 9(04).
002800         10  STATUS-MM                     PIC 9(02).
002900         10  STATUS-DD                     PIC 9(02).
002910     05  STATUS-DATE-R                     REDEFINES
002920         STATUS-DATE                       PIC 9(08).
003000     05  APPLICATION-SIGNED-DATE.
003100         10  APPLICATION-SIGNED-YYYY       PIC 9(04).
003200         10  APPLICATION-SIGNED-MM         PIC 9(02).
003300         10  APPLICATION-SIGNED-DD         PIC 9(02).
003310     05  APPLICATION-SIGNED-DATE-R         REDEFINES
003320         APPLICATION-SIGNED-DATE           PIC 9(08).
003400     05  EFFECTIVE-DATE.
003500         10  EFFECTIVE-YYYY                PIC 9(04).
003600         10  EFFECTIVE-MM                  PIC 9(02).
003700         10  EFFECTIVE-DD                  PIC 9(02).
003710     05  EFFECTIVE-DATE-R                  REDEFINES
003720         EFFECTIVE-DATE                    PIC 9(08).
003800     05  ISSUE-DATE.
003900         10  ISSUE-YYYY                    PIC 9(04).
004000         10  ISSUE-MM                      PIC 9(02).
004100         10  ISSUE-DD                      PIC 9(02).
004110     05  ISSUE-DATE-R                      REDEFINES
004120         ISSUE-DATE                        PIC 9(08).
004200     05  PLAN-CODE                         PIC X(06).
004300     05  PRODUCER-GROUP-CODE               PIC X(02).
004400     05  SPECIAL-CLASS-CODE                PIC X(02).
004410     05  PREMIUM-CLASS-CODE                PIC X.
004500     05  ISSUE-AGE                         PIC 9(03).
004600     05  MODAL-PREMIUM                     PIC S9(09)V99 COMP-3.
004700     05  FACE-AMOUNT                       PIC S9(09)V99 COMP-3.
004800     05  FIRST-YEAR-PREMIUMS COMP-3.
004900         10  F-CATEGORY-1-PREMIUMS         PIC S9(09)V99.
005000         10  F-CATEGORY-2-PREMIUMS         PIC S9(09)V99.
005100         10  F-CATEGORY-3-PREMIUMS         PIC S9(09)V99.
005200         10  F-REGULAR-PREMIUMS            PIC S9(09)V99.
005210         10  F-DUMP-IN-PREMIUMS            PIC S9(09)V99.
005220         10  F-NON-COMMISSIONABLE-PREMIUMS PIC S9(09)V99.
005300     05  RENEWAL-PREMIUMS    COMP-3.
005400         10  R-CATEGORY-1-PREMIUMS         PIC S9(09)V99.
005500         10  R-CATEGORY-2-PREMIUMS         PIC S9(09)V99.
005600         10  R-CATEGORY-3-PREMIUMS         PIC S9(09)V99.
005700         10  R-REGULAR-PREMIUMS            PIC S9(09)V99.
005710         10  R-DUMP-IN-PREMIUMS            PIC S9(09)V99.
005720         10  R-NON-COMMISSIONABLE-PREMIUMS PIC S9(09)V99.
005800     05  COI-BASIS                         PIC S9(09)V99 COMP-3.
005900     05  USER-AREA-1                       PIC X(60).
006000     05  USER-AREA-2                       PIC X(60).
006010     05  NON-STANDARD-IND                  PIC X.
006011         88  NON-STANDARD-EXISTS           VALUE 'Y'.
006020     05  NON-STANDARD-PREMIUM              PIC S9(9)V99 COMP-3.
006030     05  SPECIAL-CLASS-COMMISSION-CODE     PIC X.
006040     05  SPECIAL-CLASS-PREMIUM             PIC S9(9)V99 COMP-3.
006050     05  RATING-FACTOR-COMMISSION-CODE     PIC X.
006060     05  RATING-FACTOR-PREMIUM             PIC S9(9)V99 COMP-3.
007371*    05  FLAT-EXTRA-COMMISSION-CDES        PIC X(6).               V-D410
007400*    05  FLAT-EXTRA-COMMISSION-CODE        PIC X OCCURS 6.         V-D410
007410     05  FLAT-EXTRA-COMMISSION-CDES.                               V-D410
007420         10  FLAT-EXTRA-COMMISSION-CODE    PIC X OCCURS 6.         V-D410
007500     05  FLAT-EXTRA-PREMIUM                PIC S9(9)V99 COMP-3.
007600     05  UNDERWRITING-STATUS-CODE          PIC XX.
007700     05  ADVANCE-INDICATOR                 PIC X.
007800         88  COVERAGE-ADVANCED             VALUE 'Y'.
007900     05  COMMISSION-OPTION-CODE            PIC X(04).
008000     05  INSURED-DOB.
008100         15  INSURED-DOB-YYYY              PIC X(04).
008200         15  INSURED-DOB-MM                PIC X(02).
008300         15  INSURED-DOB-DD                PIC X(02).
008400     05  INSURED-DOB-X REDEFINES
008500         INSURED-DOB                       PIC 9(08).
008600     05  SIGNING-AGENT                     PIC X(10).
008700*    05  FILLER                            PIC X(08).              V-D410
008800*    05  FILLER                            PIC X(14).              V-D410
           05  COV-HO-RECVD-DATE.                                        ENH905
               10  COV-HO-RECVD-YYYY         PIC X(04).                  ENH905
               10  COV-HO-RECVD-MM           PIC X(02).                  ENH905
               10  COV-HO-RECVD-DD           PIC X(02).                  ENH905
           05  COV-HO-RECVD-DATE-R REDEFINES                             ENH905
               COV-HO-RECVD-DATE             PIC 9(08).                  ENH905
           05  COV-ISSUE-STATE               PIC X(03).                  ENH905
           05  COV-RESIDENT-STATE            PIC X(03).                  ENH905
           05  COV-APPLN-STATE               PIC X(03).                  ENH905
           05  COV-DELIVERY-STATE            PIC X(03).                  ENH905
           05  COV-ISSUE-COUNTY              PIC X(06).                  ENH905
F55964     05  B4-CODE                       PIC X(04).                  ENH905
F55964     05  FY-COMM-FACTOR                PIC S9V9(4) COMP-3.         ENH905
F55964     05  RN-COMM-FACTOR                PIC S9V9(4) COMP-3.         ENH905