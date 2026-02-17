000100*& DOS 01
000200*01 LICLOA-SEGMENT-UPDATE-AREA.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* ENH905   7962  2009  LICENSES AND APPOINTMENTS                 *
000900*================================================================*
001000   03  RECORD-TYPE                        PIC X(8).
001100       88  LICLOA-TYPE-RECORD             VALUE 'LICLOA'.
001200   03  OLD-LICLOA-SEGMENT-KEY.
001300       05  OLD-MSTR-COMPANY-CODE    PIC X(3).
001400       05  OLD-MSTR-AGENT-ID        PIC X(10).
001500       05  OLD-STATE-CODE           PIC X(3).
001600       05  OLD-LICENSE-TYPE         PIC X.
001700           88  OLD-FIRM-LICENSE     VALUE 'F'.
001800           88  OLD-SUBSIDIARY-LICENSE
001900                                    VALUE 'S'.
002000           88  OLD-INDIVIDUAL-LICENSE
002100                                    VALUE 'I'.
002200           88  OLD-INDIVIDUAL-BROKER-LICENSE
002300                                    VALUE 'B' .
002400           88  OLD-CORPORATE-BROKER-LICENSE
002500                                    VALUE 'C'.
002600           88  OLD-INDIVIDUAL-GA    VALUE 'G'.
002700           88  OLD-CORPORATE-GA     VALUE 'H'.
002800       05  OLD-LICENSE-LOA          PIC X(3).
002900       05  OLD-LIC-LOA-TERM-DATE.
003000           10  OLD-LIC-LOA-TERM-YYYY PIC 9(4).
003100           10  OLD-LIC-LOA-TERM-MM   PIC 9(2).
003200           10  OLD-LIC-LOA-TERM-DD   PIC 9(2).
003300       05  OLD-LIC-LOA-TERM-DATE-R REDEFINES
003400           OLD-LIC-LOA-TERM-DATE     PIC 9(8).
003500   03  LICENSE-LOA-RECORD.      COPY CIUAOLOA.
