      *& DOS 01
000200*01  LICENSE-SEGMENT.
      *================================================================*
      *                  COPYBOOK MODIFICATIONS                        *
      *================================================================*
      *  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
      * -------- ----- ----  ------------------------------------------*
      * ENH1.5   KLP   10/02 DATA INTEGRITY                            *
      * ENH905   2135  2008  ENHANCED LICENSE AND APPOINTMENT          *
      *================================================================*
001300*    05  LICENSE-SEGMENT-ALT-KEY.                                  ENH905
001400*        10  COMPANY-CODE                 PIC X(3).                ENH905
001500*        10  LICENSE-NUMBER               PIC X(15).               ENH905
001600*        10  LICENSE-TYPE                 PIC X.                   ENH905
001700*            88  FIRM-LICENSE         VALUE 'F'.                   ENH905
001800*            88  SUBSIDIARY-LICENSE   VALUE 'S'.                   ENH905
001900*            88  INDIVIDUAL-LICENSE   VALUE 'G' 'H' 'I'.           ENH905
002000*            88  BROKER-LICENSE       VALUE 'B' 'C'.               ENH905
002100*            88  NASD-LICENSE         VALUE 'N'.                   ENH905
002200*        10  AGENT-ID                     PIC X(10).               ENH905
           05  RECORD-TYPE                        PIC X(8).              ENH905
               88  LICENSE-TYPE-RECORD            VALUE 'LICENSE'.       ENH905
002300     05  LICENSE-SEGMENT-KEY.
002400*        10  COMPANY-CODE                 PIC X(3).                ENH905
002500*        10  AGENT-ID                     PIC X(10).               ENH905
002600*        10  STATE-CODE                   PIC X(3).                ENH905
002700*            88  NASD-NATIONAL-LICENSE    VALUES 'US '.            ENH905
002800*        10  LICENSE-TYPE                 PIC X.                   ENH905
002900*            88  FIRM-LICENSE             VALUE 'F'.               ENH905
003000*            88  INDIVIDUAL-LICENSE       VALUE 'I'.               ENH905
003100*            88  SUBSIDIARY-LICENSE       VALUE 'S'.               ENH905
003200*            88  NASD-LICENSE             VALUE 'N'.               ENH905
003300*        10  STATUTORY-COMPANY-CODE       PIC X(3).                ENH905
003400*        10  LICENSE-NUMBER               PIC X(15).               ENH905
               10  MSTR-COMPANY-CODE            PIC X(3).                ENH905
               10  MSTR-AGENT-ID                PIC X(10).               ENH905
               10  STATE-CODE                   PIC X(3).                ENH905
               10  LICENSE-TYPE                 PIC X.                   ENH905
                   88  VALID-LICENSE-TYPE       VALUE 'F' 'S' 'I' 'B'
                                                      'C' 'G' 'H'.
                   88  FIRM-LICENSE             VALUE 'F'.               ENH905
                   88  SUBSIDIARY-LICENSE       VALUE 'S'.               ENH905
                   88  INDIVIDUAL-LICENSE       VALUE 'I'.               ENH905
                   88  INDIVIDUAL-BROKER-LICENSE VALUE 'B' .             ENH905
                   88  CORPORATE-BROKER-LICENSE VALUE 'C'.               ENH905
                   88  INDIVDIUAL-GA            VALUE 'G'.               ENH905
                   88  CORPORATE-GA             VALUE 'H'.               ENH905
003500     05  LICENSE-DATA.
003600*        10  LICENSE-EFFECTIVE-DATE.                               ENH905
003700*            15  LICENSE-EFF-YYYY             PIC 9(4).            ENH905
003800*            15  LICENSE-EFF-MM               PIC 9(2).            ENH905
003900*            15  LICENSE-EFF-DD               PIC 9(2).            ENH905
003910*        10  LICENSE-EFFECTIVE-DATE-R         REDEFINES            ENH905
003920*            LICENSE-EFFECTIVE-DATE           PIC 9(8).            ENH905
004000*        10  TERMINATION-DATE.                                     ENH905
004100*            15  TERMINATION-YYYY             PIC 9(4).            ENH905
004200*            15  TERMINATION-MM               PIC 9(2).            ENH905
004300*            15  TERMINATION-DD               PIC 9(2).            ENH905
004310*        10  TERMINATION-DATE-R               REDEFINES            ENH905
004320*            TERMINATION-DATE                 PIC 9(8).            ENH905
004400*        10  LAST-CHANGE-OPERATOR             PIC X(8).            ENH905
004500*        10  LAST-CHANGE-DATE.                                     ENH905
004600*            15  LAST-CHANGE-YYYY             PIC 9(4).            ENH905
004700*            15  LAST-CHANGE-MM               PIC 9(2).            ENH905
004800*            15  LAST-CHANGE-DD               PIC 9(2).            ENH905
004810*        10  LAST-CHANGE-DATE-R               REDEFINES            ENH905
004820*            LAST-CHANGE-DATE                 PIC 9(8).            ENH905
004900*        10  LAST-STATUS-CHANGE-DATE.                              ENH905
005000*            15  LAST-STATUS-CHANGE-YYYY      PIC 9(4).            ENH905
005100*            15  LAST-STATUS-CHANGE-MM        PIC 9(2).            ENH905
005200*            15  LAST-STATUS-CHANGE-DD        PIC 9(2).            ENH905
005210*        10  LAST-STATUS-CHANGE-DATE-R        REDEFINES            ENH905
005220*            LAST-STATUS-CHANGE-DATE          PIC 9(8).            ENH905
005700*        10  LIC-RENEWAL-DATE.                                     ENH905
005800*            15  LIC-RENEWAL-YYYY             PIC 9(4).            ENH905
005900*            15  LIC-RENEWAL-MM               PIC 9(2).            ENH905
006000*            15  LIC-RENEWAL-DD               PIC 9(2).            ENH905
006010*        10  LIC-RENEWAL-DATE-R               REDEFINES            ENH905
006020*            LIC-RENEWAL-DATE                 PIC 9(8).            ENH905
006500*        10  LIC-RENEWAL-DURATION             PIC 99.              ENH905
006700*        10  LICENSE-STATUS                   PIC X.               ENH905
006800*            88  PENDING-STATUS               VALUE 'P'.           ENH905
006900*            88  ACTIVE-STATUS                VALUE 'A'.           ENH905
007000*            88  TERMINATED-STATUS            VALUE 'T'.           ENH905
007100*        10  PRIOR-STATUS                     PIC X.               ENH905
007200*            88  PENDING-PRIOR-STATUS         VALUE 'P'.           ENH905
007300*            88  ACTIVE-PRIOR-STATUS          VALUE 'A'.           ENH905
007400*            88  TERMINATED-PRIOR-STATUS      VALUE 'T'.           ENH905
007500*        10  CORPORATE-AGENT-ID               PIC X(10).           ENH905
007600*        10  TERMINATION-REASON               PIC X(2).            ENH905
007700*            88  FIRM-TERMINATION             VALUE 'FT'.          ENH905
007800*            88  NATIONAL-TERMINATION         VALUE 'NT'.          ENH905
007900*        10  COUNTRY-CODE                     PIC X(2).            ENH905
008000*        10  RESIDENT-IND                     PIC X.               ENH905
008100*            88  RESIDENT-YES                 VALUE 'Y'.           ENH905
008200*            88  RESIDENT-NO                  VALUE 'N'.           ENH905
008300*        10  CONTINUING-EDUCATION-CODE        PIC X.               ENH905
008400*            88  CONTINUING-ED-NOT-REQD       VALUE 'N'.           ENH905
008500*            88  CONTINUING-ED-REQUIRED       VALUE 'Y'.           ENH905
008600*            88  CONTINUING-ED-COMPLETED      VALUE 'C'.           ENH905
008900*        10  NASD-SERIES-CODE                 PIC 9(2).            ENH905
009000*        10  NASD-SERIES-CODE-REDEF REDEFINES                      ENH905
009100*            NASD-SERIES-CODE                 PIC X(2).            ENH905
009200*        10  USER-AREA-1                      PIC X(60).           ENH905
009300*        10  USER-AREA-2                      PIC X(60).           ENH905
009320*        10  COUNTY-IND                       PIC X.               ENH905
009330*            88  COUNTY-LICENSES-EXIST        VALUE 'Y'.           ENH905
009340*            88  NO-COUNTY-LICENSES           VALUE 'N'.           ENH905
009350*        10  RENEWAL-COMPANY-CODE             PIC X(3).            ENH905
      *        10  TIME-STAMP                       PIC X(26).           ENH905
009400*        10  FILLER                           PIC X(242).          ENH905
      *        10  FILLER                           PIC X(216).          ENH905
               10  LICENSE-NUMBER                   PIC X(20).           ENH905
               10  CORPORATE-AGENT-ID               PIC X(10).           ENH905
               10  COUNTRY-CODE                     PIC X(2).            ENH905
               10  RESIDENT-IND                     PIC X.               ENH905
                   88  RESIDENT-YES                 VALUE 'Y'.           ENH905
                   88  RESIDENT-NO                  VALUE 'N'.           ENH905
               10  LIC-EXPIRATION-DATE.                                  ENH905
                   15  LIC-EXPIRATION-YYYY          PIC 9(4).            ENH905
                   15  LIC-EXPIRATION-MM            PIC 9(2).            ENH905
                   15  LIC-EXPIRATION-DD            PIC 9(2).            ENH905
               10  LIC-EXPIRATION-DATE-R            REDEFINES            ENH905
                    LIC-EXPIRATION-DATE             PIC 9(8).            ENH905
               10  LAST-CHANGE-OPERATOR             PIC X(8).            ENH905
               10  LAST-CHANGE-DATE.                                     ENH905
                   15 LAST-CHANGE-YYYY              PIC 9(4).            ENH905
                   15 LAST-CHANGE-MM                PIC 9(2).            ENH905
                   15 LAST-CHANGE-DD                PIC 9(2).            ENH905
               10  LAST-CHANGE-DATE-R               REDEFINES            ENH905
                   LAST-CHANGE-DATE                 PIC 9(8).            ENH905
               10  USER-AREA                        PIC X(60).           ENH905
               10  TIME-STAMP                       PIC X(26).           ENH905
                                                                         ENH905
