      *& DOS 01
000200*01  APPOINTMENT-SEGMENT.
      *================================================================*
      *                  COPYBOOK MODIFICATIONS                        *
      *================================================================*
      *  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
      * -------- ----- ----  ------------------------------------------*
      *  ENH1.5  KLP  10/02  DATA INTEGRITY                            *
      *  ENH905   2135  2008  ENHANCED LICENSE AND APPOINTMENT         *
      *  121719  SHK  09/28/2011 ALLOW UPDATE APPT STAT COMPANY        *  121719
      *================================================================*
001300*    05  APPT-SEGMENT-ALT-KEY.                                     ENH905
001400*        10  COMPANY-CODE                         PIC X(3).        ENH905
002600*        10  STATE-CODE                           PIC X(3).        ENH905
003300*        10  STATUTORY-COMPANY-CODE               PIC X(3).        ENH905
003301*        10  AGENT-ID                             PIC X(10).       ENH905
003302*        10  APPOINTMENT-TYPE                     PIC X.           ENH905
003303*            88  FIRM-APPOINTMENT                 VALUE 'F'.       ENH905
003304*            88  SUBSIDIARY-APPOINTMENT           VALUE 'S'.       ENH905
003305*            88  INDIVIDUAL-APPOINTMENT           VALUE 'G' 'H'    ENH905
003306*                                                       'I'.       ENH905
003307*            88  BROKER-APPOINTMENT               VALUE 'B' 'C'.   ENH905
           05  RECORD-TYPE                        PIC X(8).              ENH905
               88  APPT-TYPE-RECORD               VALUE 'APPT'.          ENH905
003308     05  APPT-SEGMENT-KEY.
003309*        10  COMPANY-CODE                         PIC X(3).        ENH905
               10  MSTR-COMPANY-CODE                    PIC X(3).        ENH905
003310*        10  AGENT-ID                             PIC X(10).       ENH905
               10  MSTR-AGENT-ID                        PIC X(10).       ENH905
003311         10  STATE-CODE                           PIC X(3).
003312         10  STATUTORY-COMPANY-CODE               PIC X(3).
003313*        10  APPOINTMENT-TYPE                     PIC X.           ENH905
003314*            88  FIRM-APPOINTMENT                 VALUE 'F'.       ENH905
003315*            88  SUBSIDIARY-APPOINTMENT           VALUE 'S'.       ENH905
003316*            88  INDIVIDUAL-APPOINTMENT           VALUE 'G' 'H'    ENH905
003317*                                                       'I'.       ENH905
003318*            88  BROKER-APPOINTMENT               VALUE 'B' 'C'.   ENH905
               10  APPOINTMENT-TYPE                     PIC X.           ENH905
                   88  VALID-APPT-TYPE                  VALUE 'F' 'S'
                                                        'I' 'B' 'C' 'G'
                                                        'H'.
                   88  FIRM-APPT                        VALUE 'F'.       ENH905
                   88  SUBSIDIARY-APPT                  VALUE 'S'.       ENH905
                   88  INDIVIDUAL-APPT                  VALUE 'I'.       ENH905
                   88  INDIVIDUAL-BROKER-APPT           VALUE 'B' .      ENH905
                   88  CORPORATE-BROKER-APPT            VALUE 'C'.       ENH905
                   88  INDIVDIUAL-GA-APPT               VALUE 'G'.       ENH905
                   88  CORPORATE-GA-APPT                VALUE 'H'.       ENH905
003500     05  APPOINTMENT-DATA.
003600*        10  APPT-EFFECTIVE-DATE.                                  ENH905
003700*            15  APPT-EFF-YYYY                    PIC 9(4).        ENH905
003800*            15  APPT-EFF-MM                      PIC 9(2).        ENH905
003900*            15  APPT-EFF-DD                      PIC 9(2).        ENH905
003901*        10  APPT-EFFECTIVE-DATE-R REDEFINES                       ENH905
003902*            APPT-EFFECTIVE-DATE                  PIC 9(8).        ENH905
004000*        10  APPT-TERMINATION-DATE.                                ENH905
004100*            15  APPT-TERMINATION-YYYY            PIC 9(4).        ENH905
004200*            15  APPT-TERMINATION-MM              PIC 9(2).        ENH905
004300*            15  APPT-TERMINATION-DD              PIC 9(2).        ENH905
004301*        10  APPT-TERMINATION-DATE-R REDEFINES                     ENH905
004302*            APPT-TERMINATION-DATE                PIC 9(8).        ENH905
004400*        10  LAST-CHANGE-OPERATOR                 PIC X(8).        ENH905
004500*        10  LAST-CHANGE-DATE.                                     ENH905
004600*            15  LAST-CHANGE-YYYY                 PIC 9(4).        ENH905
004700*            15  LAST-CHANGE-MM                   PIC 9(2).        ENH905
004800*            15  LAST-CHANGE-DD                   PIC 9(2).        ENH905
004801*        10  LAST-CHANGE-DATE-R REDEFINES                          ENH905
004802*            LAST-CHANGE-DATE                     PIC 9(8).        ENH905
004900*        10  LAST-STATUS-CHANGE-DATE.                              ENH905
005000*            15  LAST-STATUS-CHANGE-YYYY          PIC 9(4).        ENH905
005100*            15  LAST-STATUS-CHANGE-MM            PIC 9(2).        ENH905
005200*            15  LAST-STATUS-CHANGE-DD            PIC 9(2).        ENH905
005201*        10  LAST-STATUS-CHANGE-DATE-R REDEFINES                   ENH905
005202*            LAST-STATUS-CHANGE-DATE              PIC 9(8).        ENH905
005700*        10  APPT-RENEWAL-DATE.                                    ENH905
005800*            15  APPT-RENEWAL-YYYY                PIC 9(4).        ENH905
005900*            15  APPT-RENEWAL-MM                  PIC 9(2).        ENH905
006000*            15  APPT-RENEWAL-DD                  PIC 9(2).        ENH905
006001*        10  APPT-RENEWAL-DATE-R                  REDEFINES        ENH905
006002*            APPT-RENEWAL-DATE                    PIC 9(8).        ENH905
006700*        10  APPT-STATUS                          PIC X.           ENH905
006800*            88  PENDING-STATUS                   VALUE 'P'.       ENH905
006900*            88  ACTIVE-STATUS                    VALUE 'A'.       ENH905
007000*            88  TERMINATED-STATUS                VALUE 'T'.       ENH905
007100*        10  PRIOR-STATUS                         PIC X.           ENH905
007200*            88  PENDING-PRIOR-STATUS             VALUE 'P'.       ENH905
007300*            88  ACTIVE-PRIOR-STATUS              VALUE 'A'.       ENH905
007400*            88  TERMINATED-PRIOR-STATUS          VALUE 'T'.       ENH905
007500*        10  CORPORATE-AGENT-ID                   PIC X(10).       ENH905
007501*        10  CORPORATE-AGENT-LICENSE-NO           PIC X(15).       ENH905
007600*        10  TERMINATION-REASON                   PIC X(2).        ENH905
007900*        10  COUNTRY-CODE                         PIC X(2).        ENH905
007901*        10  LINE-OF-BUSINESS-AREA.                                ENH905
007902*            15  LINE-OF-BUSINESS OCCURS 20 TIMES.                 ENH905
007903*                20  LOB-CODE                     PIC X(3).        ENH905
007904*                20  LOB-EFFECTIVE-DATE.                           ENH905
007905*                    25  LOB-EFF-YYYY             PIC 9(4).        ENH905
007906*                    25  LOB-EFF-MM               PIC 9(2).        ENH905
007907*                    25  LOB-EFF-DD               PIC 9(2).        ENH905
007908*                20  LOB-EFFECTIVE-DATE-R REDEFINES                ENH905
007909*                    LOB-EFFECTIVE-DATE           PIC 9(8).        ENH905
007910*                20  LOB-TERMINATION-DATE.                         ENH905
007911*                    25  LOB-TERM-YYYY            PIC 9(4).        ENH905
007912*                    25  LOB-TERM-MM              PIC 9(2).        ENH905
007913*                    25  LOB-TERM-DD              PIC 9(2).        ENH905
007914*                20  LOB-TERMINATION-DATE-R REDEFINES              ENH905
007915*                    LOB-TERMINATION-DATE         PIC 9(8).        ENH905
007916*                20  LOB-APPT-STATUS              PIC X.           ENH905
007917*                    88  PENDING-STATUS           VALUE 'P'.       ENH905
007918*                    88  ACTIVE-STATUS            VALUE 'A'.       ENH905
007919*                    88  TERMINATED-STATUS        VALUE 'T'.       ENH905
007922*                20  LOB-PRIOR-STATUS                 PIC X.       ENH905
007923*                    88  PENDING-PRIOR-STATUS     VALUE 'P'.       ENH905
007924*                    88  ACTIVE-PRIOR-STATUS      VALUE 'A'.       ENH905
007925*                    88  TERMINATED-PRIOR-STATUS  VALUE 'T'.       ENH905
007928*                20  LOB-TERMINATION-REASON       PIC X(2).        ENH905
009200*        10  USER-AREA-1                          PIC X(60).       ENH905
009300*        10  USER-AREA-2                          PIC X(60).       ENH905
      *        10  TIME-STAMP                           PIC X(26).      EENH905
009400***      10  FILLER                               PIC X(101).     EENH905
      *        10  FILLER                               PIC X(75).      EENH905
               10  CORPORATE-AGENT-ID                   PIC X(10).       ENH905
               10  CORPORATE-AGENT-LICENSE-NO           PIC X(20).       ENH905
               10  LAST-CHANGE-OPERATOR                 PIC X(8).        ENH905
               10  LAST-CHANGE-DATE.                                     ENH905
                   15  LAST-CHANGE-YYYY                 PIC 9(4).        ENH905
                   15  LAST-CHANGE-MM                   PIC 9(2).        ENH905
                   15  LAST-CHANGE-DD                   PIC 9(2).        ENH905
               10  LAST-CHANGE-DATE-R REDEFINES                          ENH905
                       LAST-CHANGE-DATE                 PIC 9(8).        ENH905
               10  USER-AREA                            PIC X(60).       ENH905
               10  TIME-STAMP                           PIC X(26).       ENH905
      *** SHK *** 09/28/2011 ************************ START ***********   121719
               10  NEW-STAT-COMPANY                     PIC X(3).         121719
      *** SHK *** 09/28/2011 ************************ END   ***********   121719
